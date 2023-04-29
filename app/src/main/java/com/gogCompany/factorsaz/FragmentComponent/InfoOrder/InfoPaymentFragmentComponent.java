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


public class InfoPaymentFragmentComponent extends Fragment {

    LinearLayout _formResultPayment;
    TextView _txtResultPayment ,_textMessagePayment , _textPricePayment , _textDescriptionPayment , _textResNumPayment , _textRefNumPayment , _textBankPayment;

    View _view;

    Context _context;
    ResultSubmitFinishPaymentModel _resultFinishSubmitPaymentModel;
    BankPaymentModel _bankPaymentModel;

    public InfoPaymentFragmentComponent(Context context , ResultSubmitFinishPaymentModel resultFinishSubmitPaymentModel) {
        this._context = context;
        this._resultFinishSubmitPaymentModel = resultFinishSubmitPaymentModel;
    }

    public InfoPaymentFragmentComponent(Context context , BankPaymentModel bankPaymentModel) {
        this._context = context;
        this._bankPaymentModel = bankPaymentModel;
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
        _textMessagePayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textMessagePayment);
        _textPricePayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textPricePayment);
        _textDescriptionPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textDescriptionPayment);
        _textResNumPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textResNumPayment);
        _textRefNumPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textRefNumPayment);
        _textBankPayment = (TextView) _view.findViewById(R.id.textView_infoPaymentFragment_textBankPayment);
    }



    private void readyView() {
        int error = _context.getResources().getColor(R.color.red_danger);
        int success = _context.getResources().getColor(R.color.green_success);

        if (_resultFinishSubmitPaymentModel != null){
            if (_resultFinishSubmitPaymentModel.getStatus()){
                _formResultPayment.setBackgroundColor(success);
                _txtResultPayment.setText(_context.getString(R.string.editText_paymentActivity_infoPaymentFragment_resultSuccess));
            }
            else {
                _formResultPayment.setBackgroundColor(error);
                _txtResultPayment.setText(_context.getString(R.string.editText_paymentActivity_infoPaymentFragment_resultError));
            }
            _textMessagePayment.setText(_resultFinishSubmitPaymentModel.getMessage());
            _textPricePayment.setText(_resultFinishSubmitPaymentModel.getAmount());
            _textDescriptionPayment.setText(_resultFinishSubmitPaymentModel.getDescription());
            _textResNumPayment.setText(_resultFinishSubmitPaymentModel.getResNum());
            _textRefNumPayment.setText(_resultFinishSubmitPaymentModel.getRefNum());
            _textBankPayment.setText(_resultFinishSubmitPaymentModel.getBankName());
        }
        else if (_bankPaymentModel != null){
            if (_bankPaymentModel.isStatusPayment()){
                _formResultPayment.setBackgroundColor(success);
            }
            else {
                _formResultPayment.setBackgroundColor(error);
            }
            _txtResultPayment.setText(_bankPaymentModel.getStatusPayment());
            _textMessagePayment.setText(_bankPaymentModel.getFullMessage());
            _textPricePayment.setText(_bankPaymentModel.getAmount());
            _textDescriptionPayment.setText(_bankPaymentModel.getDescription());
            _textResNumPayment.setText(_bankPaymentModel.getResNum());
            _textRefNumPayment.setText(_bankPaymentModel.getRefNum());
            _textBankPayment.setText(_bankPaymentModel.getPaymentName());
        }

    }

}