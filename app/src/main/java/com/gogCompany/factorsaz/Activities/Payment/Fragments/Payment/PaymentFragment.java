package com.gogCompany.factorsaz.Activities.Payment.Fragments.Payment;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPayment;


public class PaymentFragment extends Fragment implements IPaymentContract.PaymentContractView{

    IPaymentContract.PaymentContractPresenter _paymentContractPresenter;

    CardView _layoutInfoBasket;
    View _checkNet , _layoutBtnGoToPayment , _layoutBtnCheckCodeOff;
    Button _btnCancelPayment;
    EditText _inputCodeOff;
    CardView _cardViewResultCheckCodeOff;
    TextView _textResultCheckCodeOff;
    RecyclerView _listPayments;
    FrameLayout _layoutNotExistPayment;
    TextView _textPricePayment , _textOffPricePayment , _textTotalPricePayment ;

    View _view;
    OnGoToFoPayment _onGoToFoPayment;
    public PaymentFragment(OnGoToFoPayment onGoToFoPayment){
        this._onGoToFoPayment = onGoToFoPayment;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_payment, container, false);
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
        _layoutInfoBasket = (CardView) _view.findViewById(R.id.cardView_paymentFragment_layoutInfoPayment);
        _checkNet = (View) _view.findViewById(R.id.layout_paymentFragment_layoutProgressBasket);;
        _btnCancelPayment = (Button) _view.findViewById(R.id.button_PaymentFragmentPayment_btnCancelPayment);;
        _layoutBtnGoToPayment = (View) _view.findViewById(R.id.layout_paymentFragmentPayment_layoutBtnGoToPayment);

        _inputCodeOff = (EditText) _view.findViewById(R.id.editText_paymentFragmentPayment_inputCodeOff);
        _layoutBtnCheckCodeOff = (View) _view.findViewById(R.id.layout_paymentFragmentPayment_layoutBtnCheckCodeOff);
        _cardViewResultCheckCodeOff = (CardView) _view.findViewById(R.id.cardView_paymentFragmentPayment_cardViewResultCheckCodeOff);
        _textResultCheckCodeOff = (TextView) _view.findViewById(R.id.textView_paymentFragmentPayment_textResultCheckCodeOff);

        _listPayments = (RecyclerView) _view.findViewById(R.id.recyclerView_paymentFragmentPayment_listPayments);
        _layoutNotExistPayment = (FrameLayout) _view.findViewById(R.id.frameLayout_paymentFragmentPayment_layoutNotExistPayment);

        _textPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textPricePayment);
        _textOffPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textOffPricePayment);
        _textTotalPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textTotalPricePayment);
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _paymentContractPresenter = new PaymentPresenter(getContext() , getActivity() , _checkNet , _layoutBtnGoToPayment , _layoutBtnCheckCodeOff);
        _paymentContractPresenter.onAttach(this);
    }


    private void actionPage() {

    }


    @Override
    public void loadingGetData() {
        _layoutInfoBasket.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingData() {
        _layoutInfoBasket.setVisibility(View.VISIBLE);
    }


    @Override
    public void onGetListPayment(RecyclerViewItemPayment recyclerViewItemPayment, LinearLayoutManager linearLayoutManager, boolean existPayment) {
        if (existPayment){
            _listPayments.setVisibility(View.VISIBLE);
            _layoutNotExistPayment.setVisibility(View.GONE);
            _layoutBtnGoToPayment.setVisibility(View.VISIBLE);
        }
        else{
            _listPayments.setVisibility(View.GONE);
            _layoutNotExistPayment.setVisibility(View.VISIBLE);
            _layoutBtnGoToPayment.setVisibility(View.GONE);
        }
        _listPayments.setLayoutManager(linearLayoutManager);
        _listPayments.setAdapter(recyclerViewItemPayment);
    }

    @Override
    public void onGetInfoPrice(String realPrice, String offPrice, String totalPrice) {
        _textPricePayment.setText(realPrice);
        _textOffPricePayment.setText(offPrice);
        _textTotalPricePayment.setText(totalPrice);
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
    public void goToUrlRequestPayment(String urlRequest) {
        _onGoToFoPayment.goToPayment(urlRequest);
    }


    @Override
    public void onDestroyView() {
        _paymentContractPresenter.onDetach();
        super.onDestroyView();
    }


    public interface OnGoToFoPayment{
        void goToPayment(String urlPayment);
    }



}