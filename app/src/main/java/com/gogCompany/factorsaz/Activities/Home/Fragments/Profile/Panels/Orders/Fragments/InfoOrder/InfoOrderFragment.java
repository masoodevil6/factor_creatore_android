package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemBasket;

public class InfoOrderFragment extends Fragment implements IInfoOrderContract.InfoOrderPanelView , View.OnClickListener{

    private static final String ARG_ORDER_RES_NUM = "order_res_num";

    IInfoOrderContract.InfoOrderPanelPresenter _infoOrderPanelPresenter;

    View _checkNet;
    ImageView _iconBack;
    NestedScrollView _layoutInfoOrder;
    RecyclerView _ListBaskets;

    View _view;
    String _orderResNum;
    OnGetFunc _onGetFunc;



    public static InfoOrderFragment newInstance(String orderResNum) {
        InfoOrderFragment fragment = new InfoOrderFragment();
        Bundle args = new Bundle();
        args.putString(ARG_ORDER_RES_NUM, orderResNum);
        fragment.setArguments(args);
        return fragment;
    }

    public void setOnGetFunc(OnGetFunc onGetFunc) {
        this._onGetFunc = onGetFunc;
    }

    public InfoOrderFragment() {}



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._orderResNum = getArguments().getString(ARG_ORDER_RES_NUM);
        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_info_order, container, false);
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
        _iconBack = (ImageView) _view.findViewById(R.id.imageView_infoOrderPanelFragment_iconBack);
        _checkNet = (View) _view.findViewById(R.id.layout_infoOrderPanelFragment_checkNet);
        _layoutInfoOrder = (NestedScrollView) _view.findViewById(R.id.scrollView_infoOrderPanelFragment_layoutInfoOrder);
        _ListBaskets = (RecyclerView) _view.findViewById(R.id.recyclerView_infoOrderPanelFragment_ListBaskets);
    }

    private void preparationMVP() {
        _infoOrderPanelPresenter = new InfoOrderPresenter(_orderResNum , getContext() , getActivity() , getChildFragmentManager() , _checkNet);
        _infoOrderPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.imageView_infoOrderPanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
        }
    }

    @Override
    public void startLoading() {
        _layoutInfoOrder.setVisibility(View.GONE);
    }

    @Override
    public void endLoading() {
        _layoutInfoOrder.setVisibility(View.VISIBLE);
    }

    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }

    @Override
    public void notExistOrderSelected() {
        _onGetFunc.notExistOrderSelected();
    }

    @Override
    public void onGetListBasket(RecyclerViewItemBasket recyclerViewItemBasket, LinearLayoutManager linearLayoutManager) {
        _ListBaskets.setLayoutManager(linearLayoutManager);
        _ListBaskets.setAdapter(recyclerViewItemBasket);
    }


    @Override
    public void onDestroyView() {
        _infoOrderPanelPresenter.onDetach();
        super.onDestroyView();
    }



    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
        void notExistOrderSelected();
    }
}