package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.BasketPurchaseFragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormSelectedInSubscribe;

public class BasketPurchaseFragment extends Fragment implements IBasketPurchaseContract.BasketPurchaseContractView , View.OnClickListener{

    private static final String ARG_SUBSCRIBE_SLUG = "subscribe_slug";

    IBasketPurchaseContract.BasketPurchaseContractPresenter _purchaseContractPresenter;

    View _view;

    RelativeLayout _layoutInfoPayment;
    EditText _inputCodeOff;
    View _layoutBtnCheckCodeOff , _layoutBtnGoToPayment , _checkNet;
    CardView _cardViewResultCheckCodeOff ;
    FrameLayout _formCheckCodeOff;
    TextView _textResultCheckCodeOff;
    RecyclerView _listSelectedFormsInSubscribe;
    FrameLayout _layoutInfoPrice;
    View _btnCancelPayment;


    String _subscribeSlug = "";
    OnGetFunc _onGetFunc;


    public static BasketPurchaseFragment newInstance(String subscribeSlug) {
        BasketPurchaseFragment fragment = new BasketPurchaseFragment();
        Bundle args = new Bundle();
        args.putString(ARG_SUBSCRIBE_SLUG, subscribeSlug);
        fragment.setArguments(args);
        return fragment;
    }

    public void setOnGetFunc(OnGetFunc onGetFunc) {
        this._onGetFunc = onGetFunc;
    }

    public BasketPurchaseFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._subscribeSlug = getArguments().getString(ARG_SUBSCRIBE_SLUG);
        }
    }


    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_basket_purchase, container, false);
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
        _layoutInfoPayment = (RelativeLayout) _view.findViewById(R.id.relativeLayout_purchasePaymentActivity_basketPurchaseFragment_layoutInfoPayment);
        _inputCodeOff = (EditText) _view.findViewById(R.id.editText_purchasePaymentActivity_basketPurchaseFragment_inputCodeOff);
        _layoutBtnCheckCodeOff = (CardView) _view.findViewById(R.id.layout_purchasePaymentActivity_basketPurchaseFragment_layoutBtnCheckCodeOff);
        _cardViewResultCheckCodeOff = (CardView) _view.findViewById(R.id.cardView_purchasePaymentActivity_basketPurchaseFragment_cardViewResultCheckCodeOff);
        _textResultCheckCodeOff = (TextView) _view.findViewById(R.id.textView_purchasePaymentActivity_basketPurchaseFragment_textResultCheckCodeOff);
        _formCheckCodeOff = (FrameLayout) _view.findViewById(R.id.frameLayout_purchasePaymentActivity_basketPurchaseFragment_formCheckCodeOff);
        _listSelectedFormsInSubscribe = (RecyclerView) _view.findViewById(R.id.recyclerView_purchasePaymentActivity_basketPurchaseFragment_listSelectedFormsInSubscribe);
        _layoutInfoPrice = (FrameLayout) _view.findViewById(R.id.frameLayout_purchasePaymentActivity_basketPurchaseFragment_layoutInfoPrice);
        _btnCancelPayment = (View) _view.findViewById(R.id.button_purchasePaymentActivity_basketPurchaseFragment_btnCancelPayment);
        _layoutBtnGoToPayment = (View) _view.findViewById(R.id.layout_purchasePaymentActivity_basketPurchaseFragment_layoutBtnGoToPayment);
        _checkNet = (View) _view.findViewById(R.id.layout_purchasePaymentActivity_basketPurchaseFragment_layoutProgressBasket);
    }

    private void preparationMVP() {
        _purchaseContractPresenter = new BasketPurchasePresenter(_subscribeSlug , getContext() , getActivity() , getChildFragmentManager(), _checkNet , _layoutBtnCheckCodeOff , _layoutBtnGoToPayment);
        _purchaseContractPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnCancelPayment.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        switch (id){
            case R.id.button_purchasePaymentActivity_basketPurchaseFragment_btnCancelPayment:
                _onGetFunc.goToBack();
        }
    }


    @Override
    public void loadingGetData() {
        _layoutInfoPayment.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingData() {
        _layoutInfoPayment.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetRecyclerViewItemForms(RecyclerViewItemFormSelectedInSubscribe recyclerViewItemPayment, LinearLayoutManager linearLayoutManager, boolean existForm) {
        if (existForm){
            _formCheckCodeOff.setVisibility(View.VISIBLE);
        }
        else{
            _formCheckCodeOff.setVisibility(View.GONE);
        }
        _listSelectedFormsInSubscribe.setLayoutManager(linearLayoutManager);
        _listSelectedFormsInSubscribe.setAdapter(recyclerViewItemPayment);
    }

    @Override
    public String onGetInputCodeOff() {
        return _inputCodeOff.getText().toString();
    }

    @Override
    public void onGetResultCheckCodeOff(int backgroundColor, String title) {
        _cardViewResultCheckCodeOff.setVisibility(View.VISIBLE);
        _cardViewResultCheckCodeOff.setCardBackgroundColor(backgroundColor);
        _textResultCheckCodeOff.setText(title);
    }


    @Override
    public void gotoLogin(String msg) {
        _onGetFunc.gotoLogin(msg);
    }

    @Override
    public void goToSubscribeActivityWithErrorReasonSubscribeActive() {
        _onGetFunc.goToSubscribeActivityWithErrorReasonSubscribeActive();
    }

    @Override
    public void goToPayment(String subscribeSlug, String codeOff) {
        _onGetFunc.goToPayment(subscribeSlug , codeOff);
    }


    @Override
    public void onDestroyView() {
        _purchaseContractPresenter.onDetach();
        super.onDestroyView();
    }




    public interface OnGetFunc {
        void goToBack();
        void gotoLogin(String msg);
        void goToSubscribeActivityWithErrorReasonSubscribeActive();
        void goToPayment(String subscribeSlug , String codeOff);
    }


}