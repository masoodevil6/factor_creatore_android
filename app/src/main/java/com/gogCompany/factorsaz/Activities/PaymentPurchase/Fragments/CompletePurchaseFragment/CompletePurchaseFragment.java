package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;

import com.gogCompany.factorsaz.R;

import ir.cafebazaar.poolakey.entity.PurchaseInfo;


public class CompletePurchaseFragment extends Fragment implements ICompletePurchasePresenter.CompletePurchaseContractView  , View.OnClickListener{

    ICompletePurchasePresenter.CompletePurchaseContractPresenter _completePurchaseContractPresenter;

    View _view;
    FrameLayout _layoutResultPayment;
    Button _btnInfoOrder;
    View _checkNet;


    PurchaseInfo _purchaseInfo;
    OnGetFun _onGetFun;
    public CompletePurchaseFragment(PurchaseInfo purchaseInfo , OnGetFun onGetFun) {
        this._purchaseInfo = purchaseInfo;
        this._onGetFun = onGetFun;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_complete_purchase, container, false);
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
        _layoutResultPayment = (FrameLayout) _view.findViewById(R.id.frameLayout_completePurchaseFragment_layoutResultPayment);
        _btnInfoOrder = (Button) _view.findViewById(R.id.button_completePurchaseFragment_btnInfoOrder);
        _checkNet = (View) _view.findViewById(R.id.layout_completePurchaseFragment_layoutProgressResultPayment);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _completePurchaseContractPresenter = new CompletePurchasePresenter(_purchaseInfo , getContext(), getActivity() , getChildFragmentManager() , _checkNet);
        _completePurchaseContractPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnInfoOrder.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_completePurchaseFragment_btnInfoOrder:
                _completePurchaseContractPresenter.goToInfoOrder();
                break;
        }
    }

    @Override
    public void loadingGetData() {
        _layoutResultPayment.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingData() {
        _layoutResultPayment.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetErrorNotExistPayment() {
        _onGetFun.onGetErrorNotExistPayment();
    }

    @Override
    public void onGoToInfoOrder(String orderResNum) {
        _onGetFun.onGoToInfoOrder(orderResNum);
    }

    @Override
    public void stateShowBtnInfoOder(boolean statusPayment) {
        if (statusPayment){
            _btnInfoOrder.setVisibility(View.VISIBLE);
        }
        else {
            _btnInfoOrder.setVisibility(View.GONE);
        }
    }

    @Override
    public void gotoLogin(String msg) {
        _onGetFun.gotoLogin(msg);
    }

    @Override
    public void onDestroyView() {
        _completePurchaseContractPresenter.onDetach();
        super.onDestroyView();
    }



    public interface OnGetFun{
        void gotoLogin(String msg);
        void onGetErrorNotExistPayment();
        void onGoToInfoOrder(String orderResNum);
    }

}