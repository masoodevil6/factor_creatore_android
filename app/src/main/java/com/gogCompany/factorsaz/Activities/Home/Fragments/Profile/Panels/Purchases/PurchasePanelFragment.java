package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.R;


public class PurchasePanelFragment extends Fragment implements IPurchasePanelContract.PurchasePanelView {

    IPurchasePanelContract.PurchasePanelPresenter _purchasePanelPresenter;

    View _view;

    String _purchaseResNum;
    OnGetFunc _onGetFunc;
    public PurchasePanelFragment(String purchaseResNum , OnGetFunc onGetFunc) {
        this._purchaseResNum = purchaseResNum;
        this._onGetFunc = onGetFunc;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_purchase_panel, container, false);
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

    }

    private void preparationMVP() {
        _purchasePanelPresenter = new PurchasePanelPresenter(_purchaseResNum , getContext() , getActivity() , getParentFragmentManager());
        _purchasePanelPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }

    @Override
    public void onDestroyView() {
        _purchasePanelPresenter.onDetach();
        super.onDestroyView();
    }




    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }


}