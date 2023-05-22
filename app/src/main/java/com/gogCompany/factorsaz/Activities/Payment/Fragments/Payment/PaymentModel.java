package com.gogCompany.factorsaz.Activities.Payment.Fragments.Payment;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiOrderRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Banks.BankModel;
import Retrofit.Models.Banks.ResultReadyForRequestPaymentModel;
import Retrofit.Models.Banks.ResultSubmitRequestPaymentModel;
import Retrofit.Models.CodeOff.ResultCheckCodeOffModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentModel extends BaseModel {

    IPaymentContract.PaymentContractView _view;

    IApiOrderRequest _apiOrderRequest;

    Context _context;
    public PaymentModel(Context context) {
        super(context);

        this._context = context;

        _apiOrderRequest = NetworkContext.ApiOrderRequest(context);
    }



    protected void setOnGetListPayments(OnGetListPayments onGetListPayments){
        if (Helpers.isInternetConnection(_context)){
            _apiOrderRequest.getListBanks(getCookieBasket()).enqueue(new Callback<ResultReadyForRequestPaymentModel>() {
                @Override
                public void onResponse(Call<ResultReadyForRequestPaymentModel> call, Response<ResultReadyForRequestPaymentModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetListPayments.onGetListPayment(response.body());
                        }
                        else{
                            onGetListPayments.onGetError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultReadyForRequestPaymentModel> call, Throwable t) {
                    if (_view != null){
                        onGetListPayments.onGetError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetListPayments.onGetError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }
    }



    protected void setOnCheckCodeOff(String codeOff , OnGetCheckCodeOff onGetCheckCodeOff){
        if (Helpers.isInternetConnection(_context)){
            _apiOrderRequest.checkCodeOff(getCookieBasket() , codeOff).enqueue(new Callback<ResultCheckCodeOffModel>() {
                @Override
                public void onResponse(Call<ResultCheckCodeOffModel> call, Response<ResultCheckCodeOffModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetCheckCodeOff.onGetResultCheck(response.body());
                        }
                        else{
                            onGetCheckCodeOff.onGetError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultCheckCodeOffModel> call, Throwable t) {
                    if (_view != null){
                        onGetCheckCodeOff.onGetError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetCheckCodeOff.onGetError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }
    }


    protected void setOnCheckGoToPayment(String codeOff , String paymentName , OnCheckGoToPayment onCheckGoToPayment){
        if (Helpers.isInternetConnection(_context)){
            _apiOrderRequest.submitRequestPayment(getCookieBasket() , codeOff ,paymentName).enqueue(new Callback<ResultSubmitRequestPaymentModel>() {
                @Override
                public void onResponse(Call<ResultSubmitRequestPaymentModel> call, Response<ResultSubmitRequestPaymentModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onCheckGoToPayment.onGetResultCheck(response.body());
                        }
                        else{
                            onCheckGoToPayment.onGetError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultSubmitRequestPaymentModel> call, Throwable t) {
                    if (_view != null){
                        onCheckGoToPayment.onGetError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onCheckGoToPayment.onGetError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }
    }



    public interface OnGetListPayments{
        void onGetListPayment(ResultReadyForRequestPaymentModel resultReadyForRequestPaymentModel);
        void onGetError(String msg);
    }

    public interface OnGetCheckCodeOff{
        void onGetResultCheck(ResultCheckCodeOffModel resultCheckCodeOffModel);
        void onGetError(String msg);
    }

    public interface OnCheckGoToPayment{
        void onGetResultCheck(ResultSubmitRequestPaymentModel resultSubmitRequestPaymentModel);
        void onGetError(String msg);
    }
}
