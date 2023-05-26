package com.gogCompany.factorsaz.Activities.Subscribe.List;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribe;

import java.util.List;

public class ListSubscribePresenter extends ListSubscribeModel implements IListSubscribeContract.ListSubscribePresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;

    CrazyLoading<RecyclerViewItemSubscribe> crazyLoading;

    Context _context;
    Activity _activity;
    View _checkNet;
    RecyclerView _recyclerView;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ListSubscribePresenter(Context context, Activity activity ,RecyclerView recyclerView , View checkNet) {
        super(context);
        _context = context;
        _activity = activity;
        _recyclerView = recyclerView;
        _checkNet = checkNet;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IListSubscribeContract.ListSubscribeView view) {
        _view = view;

        getListSubscribes();
    }

    private void getListSubscribes() {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            crazyLoading = new CrazyLoading<RecyclerViewItemSubscribe>(_context , _checkNet,_recyclerView , linearLayoutManager ,
                    new CrazyLoading.OnGetStatusLoading<RecyclerViewItemSubscribe>() {
                        @Override
                        public void onGetDataResponse(int page, IPublicCallBackResponse publicCallBackResponse) {
                            setOnGetMoreSubscribeLoading(page , publicCallBackResponse);
                        }

                        @Override
                        public RecyclerViewItemSubscribe onReadyRecyclerViewItem(List data) {
                            return readyRecyclerViewItemSubscribe(data);
                        }

                        @Override
                        public void onGetError(String msgError) {
                            _popUpWindowMassage.showMassage(msgError);
                        }

                        @Override
                        public void onGetStatusExistRecordForFirst(boolean statusExist) {

                        }

                        @Override
                        public void onErrorUnauthenticated(String errorMsg) {

                        }
                    });
        }
    }

    public RecyclerViewItemSubscribe readyRecyclerViewItemSubscribe(List data){
        if (_view != null){
            return  new RecyclerViewItemSubscribe(_context, data, new RecyclerViewItemSubscribe.OnClickItemSubscribe() {
                @Override
                public void onClickShowForms(String subscribeSlug) {
                    _intentBetweenActivity.goToInfoSubscribeActivity(subscribeSlug);
                }

                @Override
                public void onClickImageForm(String imageSrc) {
                    _intentBetweenActivity.goToUrl(imageSrc);
                }
            });
        }
        return null;
    }

    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}





