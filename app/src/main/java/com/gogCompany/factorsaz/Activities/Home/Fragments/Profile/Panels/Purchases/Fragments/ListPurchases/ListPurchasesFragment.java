package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.ListPurchases;

import android.media.Image;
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
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Spinner;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders.ListOrderPresenter;
import com.gogCompany.factorsaz.R;


public class ListPurchasesFragment extends Fragment implements IListPurchasesContract.ListPurchasesPanelView  , View.OnClickListener{

    IListPurchasesContract.ListPurchasePanelPresenter _listPurchasePanelPresenter;

    View _view;

    ImageView _iconBack;
    EditText _editTextSearchResNum;
    CardView _btnSearchOrder;
    FrameLayout _layoutNotExistOrder;
    RecyclerView _listPurchase;
    View _checkNet;

    OnGetFunc _onGetFunc;
    public ListPurchasesFragment(OnGetFunc onGetFunc) {
        this._onGetFunc = onGetFunc;
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view =  inflater.inflate(R.layout.fragment_list_purchases, container, false);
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
        _iconBack = (ImageView) _view.findViewById(R.id.imageView_listPurchasePanelFragment_iconBack);

        _editTextSearchResNum = (EditText) _view.findViewById(R.id.editText_listPurchasePanelFragment_editTextSearchResNum);
        _btnSearchOrder = (CardView) _view.findViewById(R.id.cardView_listPurchasePanelFragment_btnSearchPurchase);

        _layoutNotExistOrder = (FrameLayout) _view.findViewById(R.id.frameLayout_listPurchasePanelFragment_layoutNotExistPurchase);

        _listPurchase = (RecyclerView) _view.findViewById(R.id.recyclerView_listPurchasePanelFragment_listPurchases);

        _checkNet = (View) _view.findViewById(R.id.layout_listPurchasePanelFragment_layoutProgressSearch);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _listPurchasePanelPresenter = new ListPurchasesPresenter(getContext() , getActivity() ,  _checkNet , _listPurchase);
        _listPurchasePanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);
        _btnSearchOrder.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_listPurchasePanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
            case R.id.cardView_listOrderPanelFragment_btnSearchOrder:
                _listPurchasePanelPresenter.setItemsSearcher(_editTextSearchResNum.getText().toString());
                break;
        }
    }



    @Override
    public void clientIsUnauthenticatedApp(String errorMsg) {
        _onGetFunc.clientIsUnauthenticatedApp(errorMsg);
    }

    @Override
    public void stateShowExistItemPurchase(boolean existItemOrder) {
        if (existItemOrder){
            _listPurchase.setVisibility(View.VISIBLE);
            _layoutNotExistOrder.setVisibility(View.GONE);
        }
        else {
            _listPurchase.setVisibility(View.GONE);
            _layoutNotExistOrder.setVisibility(View.VISIBLE);
        }
    }


    @Override
    public void gotoInfoOrderSelected(String purchaseResNum) {
        _onGetFunc.goToInfoOrderFromResNum(purchaseResNum);
    }

    @Override
    public void startLoading() {
        _layoutNotExistOrder.setVisibility(View.GONE);
    }



    @Override
    public void onDestroyView() {
        _listPurchasePanelPresenter.onDetach();
        super.onDestroyView();
    }
    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp(String errorMsg);
        void goToInfoOrderFromResNum(String purchaseResNum);
    }
}