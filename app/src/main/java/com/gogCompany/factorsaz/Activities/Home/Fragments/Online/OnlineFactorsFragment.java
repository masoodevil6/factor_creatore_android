package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.gogCompany.factorsaz.Core.G;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemOnlineFactor;
import com.squareup.picasso.Picasso;


public class OnlineFactorsFragment extends Fragment implements IOnlineFactorsContract.OnlineFactorView  , View.OnClickListener  {

    IOnlineFactorsContract.OnlineFactorPresenter _onlineFactorPresenter;
    View _view;


    EditText _editTextSearchResNum;
    CardView _btnSearchFactor , _layoutNotExistFactor;
    RecyclerView _listOnlineFactors;
    RelativeLayout _layoutActive , _layoutOnlineFactors;
    FrameLayout _layoutDeactivate;
    Button _btnGoToLogin , _btnGoToAddFactor;
    View _checkNet;
    ImageView _imageCodeOffPublic;
    SwipeRefreshLayout _refresListFactor;


    OnGetFunc _onGetFunc;

    public static OnlineFactorsFragment newInstance() {
        return new OnlineFactorsFragment();
    }

    public void setOnGetFunc(OnGetFunc onGetError){
        _onGetFunc = onGetError;
    }

    public OnlineFactorsFragment() {}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_online_factors, container, false);
        return _view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _layoutActive = (RelativeLayout) _view.findViewById(R.id.linearLayout_fragmentOnlineFactors_layoutActive);
        _layoutOnlineFactors = (RelativeLayout) _view.findViewById(R.id.relativeLayout_fragmentOnlineFactors_layoutOnlineFactors);
        _editTextSearchResNum = (EditText) _view.findViewById(R.id.editText_fragmentOnlineFactors_editTextSearchResNum);
        _btnSearchFactor = (CardView) _view.findViewById(R.id.cardView_fragmentOnlineFactors_btnSearchFactor);
        _listOnlineFactors = (RecyclerView) _view.findViewById(R.id.recyclerView_fragmentOnlineFactors_listOnlineFactors);
        _checkNet = (View) _view.findViewById(R.id.layout_fragmentOnlineFactors_layoutProgressSearch);

        _layoutDeactivate = (FrameLayout) _view.findViewById(R.id.frameLayout_fragmentOnlineFactors_layoutDeactivate);
        _btnGoToLogin = (Button) _view.findViewById(R.id.button_fragmentOnlineFactors_btnGoToLogin);

        _layoutNotExistFactor = (CardView) _view.findViewById(R.id.frameLayout_fragmentOnlineFactors_layoutNotExistFactor);
        _btnGoToAddFactor = (Button) _view.findViewById(R.id.button_fragmentOnlineFactors_btnGoToAddFactor);

        _imageCodeOffPublic = (ImageView) _view.findViewById(R.id.imageView_fragmentOnlineFactors_imageCodeOffPublic);

        _refresListFactor = (SwipeRefreshLayout) _view.findViewById(R.id.swipRefreshLayout_fragmentOnlineFactors_refresListFactor);

    }

    private void preparationMVP() {
        _onlineFactorPresenter = new OnlineFactorsPresenter(getContext() , getActivity() , _checkNet);
        _onlineFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnSearchFactor.setOnClickListener(this);
        _btnGoToLogin.setOnClickListener(this);
        _btnGoToAddFactor.setOnClickListener(this);

        _refresListFactor.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getOnlineFactor();
                _refresListFactor.setRefreshing(false);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        onSelectFragment();
    }

    public void onSelectFragment(){
        if (checkStatusLogin() && G.refreshNewFactor){
            getOnlineFactor();
            G.refreshNewFactor = false;
        }
    }


    public boolean checkStatusLogin(){
        if (_onlineFactorPresenter != null){
            if (_onlineFactorPresenter.checkLoginClient()){
                _layoutActive.setVisibility(View.VISIBLE);
                _layoutDeactivate.setVisibility(View.GONE);
                return true;
            }
            else {
                _layoutActive.setVisibility(View.GONE);
                _layoutDeactivate.setVisibility(View.VISIBLE);
                return false;
            }
        }
        return  false;
    }



    @Override
    public void loadingGetData() {
        _layoutOnlineFactors.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingData() {
        _layoutOnlineFactors.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetListOnlineFactors(RecyclerViewItemOnlineFactor recyclerViewItemOnlineFactor, LinearLayoutManager linearLayoutManager, boolean existFactor) {
        if (existFactor){
            _layoutOnlineFactors.setVisibility(View.VISIBLE);
            _layoutNotExistFactor.setVisibility(View.GONE);
        }
        else {
            _layoutOnlineFactors.setVisibility(View.GONE);
            _layoutNotExistFactor.setVisibility(View.VISIBLE);
        }
        _listOnlineFactors.setLayoutManager(linearLayoutManager);
        _listOnlineFactors.setAdapter(recyclerViewItemOnlineFactor);
    }

    @Override
    public void onGetImageCodeOffPublic(String image) {
        _imageCodeOffPublic.setVisibility(View.VISIBLE);
        Picasso.with(getContext()).load(image).into(_imageCodeOffPublic);
    }

    @Override
    public void clientIsUnauthenticatedApp() {
        if (_onGetFunc != null){
            _onGetFunc.onUnauthenticated();
        }
        checkStatusLogin();
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.cardView_fragmentOnlineFactors_btnSearchFactor:
                getOnlineFactor();
                break;
            case R.id.button_fragmentOnlineFactors_btnGoToLogin:
                if (_onGetFunc != null){
                    _onGetFunc.gotoLogin();
                }
                break;
            case R.id.button_fragmentOnlineFactors_btnGoToAddFactor:
                if (_onGetFunc != null){
                    _onGetFunc.gotoAddFactor();
                }
                break;
        }
    }

    public void onRequestPermissionsResultInFragment(int requestCode, String[] permissions, int[] grantResults) {
        _onlineFactorPresenter.onRequestPermissionsResult(requestCode , permissions , grantResults);
    }



    @Override
    public void onDestroyView() {
        _onlineFactorPresenter.onDetach();
        super.onDestroyView();
    }

    //// =========================================
    public void getOnlineFactor(){
        if (_onlineFactorPresenter != null){
            _onlineFactorPresenter.getOnlineFactor(!(_editTextSearchResNum.getText().toString().equals("")) ? _editTextSearchResNum.getText().toString() : "");
        }
    }



    public interface OnGetFunc {
        void onUnauthenticated();
        void gotoLogin();
        void gotoAddFactor();
    }
}