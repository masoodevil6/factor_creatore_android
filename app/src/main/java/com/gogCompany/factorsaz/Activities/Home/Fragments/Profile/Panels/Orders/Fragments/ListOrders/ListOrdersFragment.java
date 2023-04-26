package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders;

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

public class ListOrdersFragment extends Fragment implements IListOrderContract.ListOrderPanelView{

    IListOrderContract.ListOrderPanelPresenter _listOrderPanelPresenter;

    View _view;
    OnGetFunc _onGetFunc;
    public ListOrdersFragment(OnGetFunc onGetFunc){
        this._onGetFunc = onGetFunc;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_list_orders, container, false);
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
        _listOrderPanelPresenter = new ListOrderPresenter(getContext() , getActivity());
        _listOrderPanelPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onDestroyView() {
        _listOrderPanelPresenter.onDetach();
        super.onDestroyView();
    }


    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
        void goToInfoOrderFromResNum(String orderResNum);
    }
}