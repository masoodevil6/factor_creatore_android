package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders;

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


public class OrderPanelFragment extends Fragment implements IOrderPanelContract.OrderPanelView {

    IOrderPanelContract.OrderPanelPresenter _orderPanelPresenter;

    View _view;
    OnGetFunc _onGetFunc;
    String _orderResNum;
    public OrderPanelFragment(String orderResNum , OnGetFunc onGetFunc){
        this._onGetFunc = onGetFunc;
        this._orderResNum = orderResNum;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_panel_order, container, false);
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
        _orderPanelPresenter = new OrderPanelPresenter(_orderResNum , getContext() , getActivity() , getParentFragmentManager());
        _orderPanelPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }



    @Override
    public void onDestroyView() {
        _orderPanelPresenter.onDetach();
        super.onDestroyView();
    }



    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }

}