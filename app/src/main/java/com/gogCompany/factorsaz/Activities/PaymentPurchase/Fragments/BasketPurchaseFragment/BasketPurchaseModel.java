package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.BasketPurchaseFragment;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Payment.Fragments.Payment.PaymentModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import Public.Helpers;
import Retrofit.APIs.IApiCafeBazaarPaymentRequest;
import Retrofit.APIs.IApiOrderRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Banks.ResultReadyForRequestPaymentModel;
import Retrofit.Models.CodeOff.ResultCheckCodeOffModel;
import Retrofit.Models.Subscribes.SubscribeAndSelectedFormsModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BasketPurchaseModel extends BaseModel {

    IBasketPurchaseContract.BasketPurchaseContractView _view;

    IApiOrderRequest _apiOrderRequest;
    IApiCafeBazaarPaymentRequest _apiCafeBazaarPaymentRequest;

    Context _context;
    public BasketPurchaseModel(Context context) {
        super(context);

        this._context = context;
        _apiOrderRequest = NetworkContext.ApiOrderRequest(context);
        _apiCafeBazaarPaymentRequest = NetworkContext.ApiCafeBazaarPaymentRequest(context);
    }


    protected void setOnGetSubscribeAndSelectedForms(String subscribeSlug , OnGetSubscribeAndSelectedForms onGetSubscribeAndSelectedForms){
        if (Helpers.isInternetConnection(_context)){
            _apiCafeBazaarPaymentRequest.subscribeAndSelectedForms(subscribeSlug).enqueue(new Callback<SubscribeAndSelectedFormsModel>() {
                @Override
                public void onResponse(Call<SubscribeAndSelectedFormsModel> call, Response<SubscribeAndSelectedFormsModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetSubscribeAndSelectedForms.onGetData(response.body());
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            onGetSubscribeAndSelectedForms.onGetError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                        else{
                            onGetSubscribeAndSelectedForms.onGetError(Helpers.getPublicErrorResponse(_context) , false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<SubscribeAndSelectedFormsModel> call, Throwable t) {
                    if (_view != null){
                        onGetSubscribeAndSelectedForms.onGetError(Helpers.getPublicErrorResponse(_context) , false);
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetSubscribeAndSelectedForms.onGetError(Helpers.getPublicErrorNotExistInternet(_context)  , false);
            }
        }
    }


    protected void setOnCheckCodeOff(String subscribeSlug , String codeOff , OnGetCheckCodeOff onGetCheckCodeOff){
        if (Helpers.isInternetConnection(_context)){
            _apiCafeBazaarPaymentRequest.checkCodeOff(subscribeSlug , codeOff).enqueue(new Callback<ResultCheckCodeOffModel>() {
                @Override
                public void onResponse(Call<ResultCheckCodeOffModel> call, Response<ResultCheckCodeOffModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetCheckCodeOff.onGetResultCheck(response.body());
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            onGetCheckCodeOff.onGetError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                        else{
                            onGetCheckCodeOff.onGetError(Helpers.getPublicErrorResponse(_context) , false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultCheckCodeOffModel> call, Throwable t) {
                    if (_view != null){
                        onGetCheckCodeOff.onGetError(Helpers.getPublicErrorResponse(_context)  , false);
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetCheckCodeOff.onGetError(Helpers.getPublicErrorNotExistInternet(_context) , false );
            }
        }
    }




    public interface OnGetSubscribeAndSelectedForms{
        void onGetData(SubscribeAndSelectedFormsModel subscribeAndSelectedFormsModel);
        void onGetError(String errorMsg , boolean Unauthenticated);
    }


    public interface OnGetCheckCodeOff{
        void onGetResultCheck(ResultCheckCodeOffModel resultCheckCodeOffModel);
        void onGetError(String msg , boolean Unauthenticated);
    }
}
