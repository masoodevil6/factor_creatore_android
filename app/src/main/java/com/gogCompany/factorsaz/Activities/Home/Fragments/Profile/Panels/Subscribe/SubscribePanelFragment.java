package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Subscribe;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribeActive;


public class SubscribePanelFragment extends Fragment implements ISubscribePanelContract.SubscribePanelView , View.OnClickListener{

    ISubscribePanelContract.SubscribePanelPresenter _subscribePanelPresenter;
    View _view;

    ImageView _iconBack;
    FrameLayout _layoutNotExistSubscribe;
    RecyclerView _listSubscribe;
    Button _btnGoToListSubscribes;
    View _checkNet;


    OnGetFunc _onGetFunc;
    public SubscribePanelFragment(OnGetFunc onGetFunc) {
        _onGetFunc = onGetFunc;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view =  inflater.inflate(R.layout.fragment_subscribe_panel, container, false);
        return _view;
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _iconBack = (ImageView) _view.findViewById(R.id.imageView_subscribePanelFragment_iconBack);
        _listSubscribe = (RecyclerView) _view.findViewById(R.id.recyclerView_subscribePanelFragment_listSubscribe);
        _checkNet = (View) _view.findViewById(R.id.layout_subscribePanelFragment_checkNet);
        _layoutNotExistSubscribe = (FrameLayout) _view.findViewById(R.id.frameLayout_subscribePanelFragment_layoutNotExistSubscribe);
        _btnGoToListSubscribes = (Button) _view.findViewById(R.id.button_subscribePanelFragment_btnGoToListSubscribes);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _subscribePanelPresenter = new SubscribePanelPresenter(getContext() , getActivity() , _checkNet);
        _subscribePanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);
        _btnGoToListSubscribes.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_subscribePanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
            case R.id.button_subscribePanelFragment_btnGoToListSubscribes:
                _subscribePanelPresenter.gotoListSubscribesActivity();
                break;
        }
    }



    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }

    @Override
    public void onGetListSubscribeActive(RecyclerViewItemSubscribeActive recyclerViewItemSubscribeActive, LinearLayoutManager linearLayoutManager, boolean existSubscribe) {
        if (existSubscribe){
            _layoutNotExistSubscribe.setVisibility(View.GONE);
            _listSubscribe.setVisibility(View.VISIBLE);

            _listSubscribe.setLayoutManager(linearLayoutManager);
            _listSubscribe.setAdapter(recyclerViewItemSubscribeActive);
        }
        else {
            _layoutNotExistSubscribe.setVisibility(View.VISIBLE);
            _listSubscribe.setVisibility(View.GONE);
        }
    }


    @Override
    public void onDestroyView() {
        _subscribePanelPresenter.onDetach();
        super.onDestroyView();
    }




    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }
}