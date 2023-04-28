package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Spinner;

import com.gogCompany.factorsaz.R;

public class ListOrdersFragment extends Fragment implements IListOrderContract.ListOrderPanelView , View.OnClickListener{

    IListOrderContract.ListOrderPanelPresenter _listOrderPanelPresenter;

    Spinner _spinnerSearchIsFinish;
    EditText _editTextSearchResNum;
    CardView _btnSearchOrder;
    FrameLayout _layoutNotExistOrder;
    RecyclerView _listOrders;
    View _checkNet;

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
        _spinnerSearchIsFinish = (Spinner) _view.findViewById(R.id.spinner_listOrderPanelFragment_spinnerSearchIsFinish);
        _editTextSearchResNum = (EditText) _view.findViewById(R.id.editText_listOrderPanelFragment_editTextSearchResNum);
        _btnSearchOrder = (CardView) _view.findViewById(R.id.cardView_listOrderPanelFragment_btnSearchOrder);

        _layoutNotExistOrder = (FrameLayout) _view.findViewById(R.id.frameLayout_listOrderPanelFragment_layoutNotExistOrder);

        _listOrders = (RecyclerView) _view.findViewById(R.id.recyclerView_listOrderPanelFragment_listOrders);

        _checkNet = (View) _view.findViewById(R.id.layout_listOrderPanelFragment_layoutProgressSearch);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _listOrderPanelPresenter = new ListOrderPresenter(getContext() , getActivity() ,  _checkNet , _listOrders);
        _listOrderPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnSearchOrder.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.cardView_listOrderPanelFragment_btnSearchOrder:
                readyForSendItemsSearch();
                break;
        }
    }


    @Override
    public void readyItemsSpinnerIsFinish(ArrayAdapter arrayAdapter) {
        _spinnerSearchIsFinish.setAdapter(arrayAdapter);
    }

    @Override
    public void stateShowExistItemOrder(boolean existItemOrder) {
        if (existItemOrder){
            _listOrders.setVisibility(View.VISIBLE);
            _layoutNotExistOrder.setVisibility(View.GONE);
        }
        else {
            _listOrders.setVisibility(View.GONE);
            _layoutNotExistOrder.setVisibility(View.VISIBLE);
        }
    }


    private void readyForSendItemsSearch() {
        _listOrderPanelPresenter.setItemsSearcher(_editTextSearchResNum.getText().toString() , _spinnerSearchIsFinish.getSelectedItem().toString());
    }


    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }


    @Override
    public void gotoInfoOrderSelected(String orderResNum) {
        _onGetFunc.goToInfoOrderFromResNum(orderResNum);
    }

    @Override
    public void startLoading() {
        _layoutNotExistOrder.setVisibility(View.GONE);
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