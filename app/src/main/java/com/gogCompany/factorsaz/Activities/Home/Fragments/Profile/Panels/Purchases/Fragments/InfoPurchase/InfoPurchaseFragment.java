package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.InfoPurchase;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder.InfoOrderFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder.InfoOrderPresenter;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemBasket;


public class InfoPurchaseFragment extends Fragment implements IInfoPurchaseContract.InfoPurchasePanelView , View.OnClickListener {

    IInfoPurchaseContract.InfoPurchasePanelPresenter _infoPurchasePanelPresenter;

    View _checkNet;
    ImageView _iconBack;
    NestedScrollView _layoutInfoPurchase;
    RecyclerView _ListBaskets;


    View _view;
    String _purchaseResNum;
    OnGetFunc _onGetFunc;
    public InfoPurchaseFragment(String purchaseResNum , OnGetFunc onGetFunc) {
        this._purchaseResNum = purchaseResNum;
        this._onGetFunc = onGetFunc;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_info_purchase, container, false);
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
        _iconBack = (ImageView) _view.findViewById(R.id.imageView_infoPurchasePanelFragment_iconBack);
        _checkNet = (View) _view.findViewById(R.id.layout_infoPurchasePanelFragment_checkNet);
        _layoutInfoPurchase = (NestedScrollView) _view.findViewById(R.id.scrollView_infoPurchasePanelFragment_layoutInfoPurchase);
        _ListBaskets = (RecyclerView) _view.findViewById(R.id.recyclerView_infoPurchasePanelFragment_ListBaskets);
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoPurchasePanelPresenter = new InfoPurchasePresenter(_purchaseResNum , getContext() , getActivity() , getChildFragmentManager() , _checkNet);
        _infoPurchasePanelPresenter.onAttach(this);

    }


    private void actionPage() {
        _iconBack.setOnClickListener(this);
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.imageView_infoPurchasePanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
        }
    }



    @Override
    public void startLoading() {
        _layoutInfoPurchase.setVisibility(View.GONE);
    }

    @Override
    public void endLoading() {
        _layoutInfoPurchase.setVisibility(View.VISIBLE);
    }

    @Override
    public void clientIsUnauthenticatedApp(String errorMsg) {
        _onGetFunc.clientIsUnauthenticatedApp(errorMsg);
    }

    @Override
    public void notExistPurchaseSelected() {
        _onGetFunc.notExistPurchaseSelected();
    }

    @Override
    public void onGetListBasket(RecyclerViewItemBasket recyclerViewItemBasket, LinearLayoutManager linearLayoutManager) {
        _ListBaskets.setLayoutManager(linearLayoutManager);
        _ListBaskets.setAdapter(recyclerViewItemBasket);
    }


    @Override
    public void onDestroyView() {
        _infoPurchasePanelPresenter.onDetach();
        super.onDestroyView();
    }


    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp(String errorMsg);
        void notExistPurchaseSelected();
    }
}