package com.gogCompany.factorsaz.Publics.Views;

import android.content.Context;
import android.os.Handler;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CrazyLoading<D ,  T extends BasePagerRecyclerView> {

    T _recyclerAdapter;
    LoadingDataLayout loadingDataLayout;

    boolean existMoreSubscribe = true;
    List<D> _data = new ArrayList<>();
    int _page=1;
    boolean loadingMoreData= false;

    Context _context;
    RecyclerView _recyclerView;
    LinearLayoutManager _linearLayoutManager;
    OnGetStatusLoading<D , T> _onGetStatusLoading;
    public CrazyLoading(Context context , View _checkNet , RecyclerView recyclerView, LinearLayoutManager linearLayoutManager , OnGetStatusLoading<D , T> onGetStatusLoading){
        _context = context;
        _recyclerView = recyclerView;
        _onGetStatusLoading = onGetStatusLoading;
        _linearLayoutManager = linearLayoutManager;

        loadingDataLayout=new LoadingDataLayout(context , _checkNet);
        onStartLoading();
    }

    private void onStartLoading(){
        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getDataResponse(true);
            }
        });
    }


    private void startGetMoreDataResponse(LinearLayoutManager linearLayoutManager) {
        if (!loadingMoreData) {
            if (linearLayoutManager != null && linearLayoutManager.findLastCompletelyVisibleItemPosition() == _data.size() - 1) {
                //bottom of list!
                if (existMoreSubscribe){
                    getMoreDataResponse();
                    loadingMoreData = true;
                }
            }
        }
    }

    private void getMoreDataResponse() {
        _data.add(null);
        _recyclerAdapter.notifyItemInserted(_data.size() - 1);

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (_data.size() > 0){
                    _data.remove(_data.size() - 1);
                    int scrollPosition = _data.size();
                    _recyclerAdapter.notifyItemRemoved(scrollPosition);

                    ////
                    _page ++;
                    getDataResponse(false);
                }
            }
        }, 1500);
    }

    //// ---------------------------------------------------------
    //   On Get Data Response
    //// ---------------------------------------------------------
    private void getDataResponse(boolean isForStart ) {
        IPublicCallBackResponse<D> publicCallBackResponse = new IPublicCallBackResponse<D>() {
            @Override
            public void onGetData(List<D> data, boolean existNextPage) {
                if (isForStart){
                    _data = data;
                    _recyclerAdapter = _onGetStatusLoading.onReadyRecyclerViewItem(_data);
                    readyRecyclerViewList();

                    if (_page == 1){
                        boolean existItemOrder = false;
                        if (data.size() > 0){
                            existItemOrder = true;
                        }
                        _onGetStatusLoading.onGetStatusExistRecordForFirst(existItemOrder);
                    }
                }
                else {
                    _data.addAll(_data.size() , data);
                    _recyclerAdapter.notifyDataSetChanged();
                    loadingMoreData = false;
                }

                existMoreSubscribe = existNextPage;
                loadingDataLayout.finishLoadingData();
            }

            @Override
            public void onGetError(String msgError) {
                _onGetStatusLoading.onGetError(msgError);
                loadingDataLayout.showErrorLayout();
            }

            @Override
            public void onErrorUnauthenticated(String errorMsg) {
                _onGetStatusLoading.onErrorUnauthenticated(errorMsg);
                loadingDataLayout.showErrorLayout();
            }
        };
        _onGetStatusLoading.onGetDataResponse(_page , publicCallBackResponse);
    }


    private void readyRecyclerViewList() {
        _recyclerView.setLayoutManager(_linearLayoutManager);
        _recyclerView.setAdapter(_recyclerAdapter);
        scrollGetMoreData();
    }

    private void scrollGetMoreData() {
        _recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);

                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                startGetMoreDataResponse(linearLayoutManager);
            }
        });
    }

    public void resetPagerRecyclerView(){
        existMoreSubscribe = true;
        //_recyclerAdapter.resetRecyclerView();
        _data = new ArrayList<>();
        _page=1;
        loadingMoreData= false;
        onStartLoading();
    }

    //// ===============================================
    public interface OnGetStatusLoading<D , T>{
        void onGetDataResponse(int page , IPublicCallBackResponse<D> publicCallBackResponse);
        T onReadyRecyclerViewItem(List<D> data);
        void onGetError(String msgError);
        void onGetStatusExistRecordForFirst(boolean statusExist);
        void onErrorUnauthenticated(String errorMsg);
    }
}
