package com.gogCompany.factorsaz.FragmentComponent.InfoOrder;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;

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

import Retrofit.Models.Banks.BankPaymentModel;
import Retrofit.Models.Banks.ResultSubmitFinishPaymentModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;


public class InfoPaymentFragmentComponent extends Fragment {

    LinearLayout _formResultPayment ,
            _formTextMessagePayment , _formTextPricePayment , _formTextDescriptionPayment , _formTextResNumPayment , _formTextRefNumPayment , _formTextBankPayment;


    TextView _txtResultPayment ,_textMessagePayment , _textPricePayment , _textDescriptionPayment , _textResNumPayment , _textRefNumPayment , _textBankPayment;

    View _view;

    Context _context;
    ResultSubmitFinishPaymentModel _resultFinishSubmitPaymentModel;
    BankPaymentModel _bankPaymentModel;
    PhoneStorePurchaseModel _phoneStorePurchaseModel;

    public InfoPaymentFragmentComponent(Context context , ResultSubmitFinishPaymentModel resultFinishSubmitPaymentModel) {
        this._context = context;
        this._resultFinishSubmitPaymentModel = resultFinishSubmitPaymentModel;
    }

    public InfoPaymentFragmentComponent(Context context , BankPaymentModel bankPaymentModel) {
        this._context = context;
        this._bankPaymentModel = bankPaymentModel;
    }

    public InfoPaymentFragmentComponent(Context context , PhoneStorePurchaseModel phoneStorePurchaseModel) {
        this._context = context;
        this._phoneStorePurchaseModel = phoneStorePurchaseModel;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view =  inflater.inflate(R.layout.fragment_info_pyment_component, container, false);
        return _view;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        readyView();
    }


    private void castViews() {
        _formResultPayment = (LinearLayout) _view.findViewById(R.id.linearLayout_infoPaymentFragment_formResultPayment);
        _txtResultPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_txtResultPayment);

        _formTextMessagePayment = (LinearLayout) _view.findViewById(R.id.frameLayout_infoPaymentFragment_formTextMessagePayment);
        _textMessagePayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textMessagePayment);

        _formTextPricePayment = (LinearLayout) _view.findViewById(R.id.frameLayout_infoPaymentFragment_formTextPricePayment);
        _textPricePayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textPricePayment);

        _formTextDescriptionPayment = (LinearLayout) _view.findViewById(R.id.frameLayout_infoPaymentFragment_formTextDescriptionPayment);
        _textDescriptionPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textDescriptionPayment);

        _formTextResNumPayment = (LinearLayout) _view.findViewById(R.id.frameLayout_infoPaymentFragment_formTextResNumPayment);
        _textResNumPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textResNumPayment);

        _formTextRefNumPayment = (LinearLayout) _view.findViewById(R.id.frameLayout_infoPaymentFragment_formTextRefNumPayment);
        _textRefNumPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textRefNumPayment);

        _formTextBankPayment = (LinearLayout) _view.findViewById(R.id.frameLayout_infoPaymentFragment_formTextBankPayment);
        _textBankPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textBankPayment);
    }


    private void readyView() {

        if (_phoneStorePurchaseModel != null){
            setValueView(
                    _phoneStorePurchaseModel.isPurchaseStatus() , "" ,
                    _phoneStorePurchaseModel.getPurchaseStateTitle() , _phoneStorePurchaseModel.getPaymentPrice() ,
                    "" , _phoneStorePurchaseModel.getResNum() ,
                    _phoneStorePurchaseModel.getOrderId() , _phoneStorePurchaseModel.getPhoneStoreTitle()
            );
        }
        else {
            if (_resultFinishSubmitPaymentModel != null){
                setValueView(
                        _resultFinishSubmitPaymentModel.getStatus() , "" ,
                        _resultFinishSubmitPaymentModel.getMessage() , _resultFinishSubmitPaymentModel.getPaymentPrice() ,
                        _resultFinishSubmitPaymentModel.getDescription() , _resultFinishSubmitPaymentModel.getResNum() ,
                        _resultFinishSubmitPaymentModel.getRefNum() , _resultFinishSubmitPaymentModel.getBankName()
                );
            }
            else if (_bankPaymentModel != null){
                setValueView(
                        _bankPaymentModel.isStatusPayment() , _bankPaymentModel.getStatusPayment() ,
                        _bankPaymentModel.getFullMessage() , _bankPaymentModel.getAmount() ,
                        _bankPaymentModel.getDescription() , _bankPaymentModel.getResNum() ,
                        _bankPaymentModel.getRefNum() , _bankPaymentModel.getPaymentName()
                );
            }
        }

    }



    private void setValueView(boolean status , String statusTitle , String message , String amount , String description , String resNum , String refNum , String bankName){
        int error = _context.getResources().getColor(R.color.red_danger);
        int success = _context.getResources().getColor(R.color.green_success);


        if (status){
            _formResultPayment.setBackgroundColor(success);
        }
        else {
            _formResultPayment.setBackgroundColor(error);
        }


        if (statusTitle == null || statusTitle.equals("")){
            statusTitle = _context.getString(R.string.editText_paymentActivity_infoPaymentFragment_resultError);
            if (status){
                statusTitle = _context.getString(R.string.editText_paymentActivity_infoPaymentFragment_resultSuccess);
            }
        }
        _txtResultPayment.setText(statusTitle);



        if (message != null && !message.equals("")){
            _textMessagePayment.setText(message);
        }
        else {
            _formTextMessagePayment.setVisibility(View.GONE);
        }
        //--------
        if (amount != null && !amount.equals("")){
            _textPricePayment.setText(amount);
        }
        else {
            _formTextPricePayment.setVisibility(View.GONE);
        }
        //--------
        if (description != null && !description.equals("")){
            _textDescriptionPayment.setText(description);
        }
        else {
            _formTextDescriptionPayment.setVisibility(View.GONE);
        }
        //--------
        if (resNum != null && !resNum.equals("")){
            _textResNumPayment.setText(resNum);
        }
        else {
            _formTextResNumPayment.setVisibility(View.GONE);
        }
        //--------
        if (refNum != null && !refNum.equals("")){
            _textRefNumPayment.setText(refNum);
        }
        else {
            _formTextRefNumPayment.setVisibility(View.GONE);
        }
        //--------
        if (bankName != null && !bankName.equals("")){
            _textBankPayment.setText(bankName);
        }
        else {
            _formTextBankPayment.setVisibility(View.GONE);
        }

    }

}