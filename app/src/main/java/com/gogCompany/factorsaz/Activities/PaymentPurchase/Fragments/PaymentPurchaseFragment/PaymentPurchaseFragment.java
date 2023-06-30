package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.PaymentPurchaseFragment;

import android.os.Build;
import android.os.Bundle;

import androidx.activity.result.ActivityResultRegistry;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;

import ir.cafebazaar.poolakey.entity.PurchaseInfo;


public class PaymentPurchaseFragment extends Fragment implements IPaymentPurchaseContract.PaymentPurchaseContractView {

    private static final String ARG_SUBSCRIBE_SLUG = "subscribe_slug";
    private static final String ARG_CODE_OFF = "code_off";

    IPaymentPurchaseContract.PaymentPurchaseContractPresenter _paymentPurchaseContractPresenter;

    View _view;
    TextView _textLoadingPayment;
    View _checkNet;

    String _subscribeSlug;
    String _codeOff;
    OnGetFunc _onGetFunc;
    ActivityResultRegistry _activityResultRegistry;


    public static PaymentPurchaseFragment newInstance(String subscribeSlug , String codeOff , ActivityResultRegistry activityResultRegistry) {
        PaymentPurchaseFragment fragment = new PaymentPurchaseFragment(activityResultRegistry);
        Bundle args = new Bundle();
        args.putString(ARG_SUBSCRIBE_SLUG, subscribeSlug);
        args.putString(ARG_CODE_OFF, codeOff);
        fragment.setArguments(args);
        return fragment;
    }



    public void  setOnGetFunc(OnGetFunc onGetFunc ) {
        this._onGetFunc = onGetFunc;
    }


    public PaymentPurchaseFragment(ActivityResultRegistry activityResultRegistry) {
        this._activityResultRegistry = activityResultRegistry;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._subscribeSlug = getArguments().getString(ARG_SUBSCRIBE_SLUG);
            this._codeOff = getArguments().getString(ARG_CODE_OFF);
        }
    }




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_payment_purchase, container, false);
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
        _textLoadingPayment = (TextView) _view.findViewById(R.id.textView_purchasePaymentActivity_paymentPurchaseFragment_textLoadingPayment);
        _checkNet = (View) _view.findViewById(R.id.layout_purchasePaymentActivity_paymentPurchaseFragment_layoutProgressPayment);
    }

    private void preparationMVP() {
        _paymentPurchaseContractPresenter = new PaymentPurchasePresenter(_subscribeSlug , _codeOff , getContext() , getActivity() , _checkNet , _activityResultRegistry);
        _paymentPurchaseContractPresenter.onAttach(this);
    }

    private void actionPage() {

    }


    @Override
    public void hideLoadingText() {
        _textLoadingPayment.setVisibility(View.GONE);
    }

    @Override
    public void showLoadingText() {
        _textLoadingPayment.setVisibility(View.VISIBLE);
    }

    @Override
    public void gotoLogin(String msg) {
        _onGetFunc.gotoLogin(msg);
    }

    @Override
    public void cancelPayment() {
        _onGetFunc.cancelPayment();
    }

    @Override
    public void competePurchase(PurchaseInfo purchaseInfo) {
        _onGetFunc.completePurchase(purchaseInfo);
    }


    @Override
    public void onDestroyView() {
        _paymentPurchaseContractPresenter.onDetach();
        super.onDestroyView();
    }



    public interface OnGetFunc {
        void gotoLogin(String msg);
        void cancelPayment();
        void completePurchase(PurchaseInfo purchaseInfo);
    }



}