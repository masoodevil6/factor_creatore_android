package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.PaymentPurchaseFragment;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import Public.Helpers;
import Retrofit.APIs.IApiCafeBazaarPaymentRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.PhoneStore.ResultSaveBasketCafeBazaarModel;
import Retrofit.Models.Subscribes.SubscribeAndSelectedFormsModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentPurchaseModel extends BaseModel {

    IPaymentPurchaseContract.PaymentPurchaseContractView _view;
    IApiCafeBazaarPaymentRequest _apiCafeBazaarPaymentRequest;

    Context _context;
    public PaymentPurchaseModel(Context context) {
        super(context);
        this._context = context;

        _apiCafeBazaarPaymentRequest = NetworkContext.ApiCafeBazaarPaymentRequest(context);
    }



    protected void setOnGetRsaPhoneStore(String subscribeSlug , String codeOff , OnGetRsaPhoneStore onGetRsaPhoneStore){
        if (Helpers.isInternetConnection(_context)){

            _apiCafeBazaarPaymentRequest.saveBasketCafeBazaar(subscribeSlug ,codeOff ).enqueue(new Callback<ResultSaveBasketCafeBazaarModel>() {
                @Override
                public void onResponse(Call<ResultSaveBasketCafeBazaarModel> call, Response<ResultSaveBasketCafeBazaarModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetRsaPhoneStore.onGetData(response.body());
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            onGetRsaPhoneStore.onGetError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                        else{
                            onGetRsaPhoneStore.onGetError(Helpers.getPublicErrorResponse(_context) , false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultSaveBasketCafeBazaarModel> call, Throwable t) {
                    if (_view != null){
                        onGetRsaPhoneStore.onGetError(Helpers.getPublicErrorResponse(_context)  , false);
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetRsaPhoneStore.onGetError(Helpers.getPublicErrorNotExistInternet(_context) , false );
            }
        }
    }


    public interface OnGetRsaPhoneStore{
        void onGetData(ResultSaveBasketCafeBazaarModel resultSaveBasketCafeBazaarModel);
        void onGetError(String errorMsg , boolean Unauthenticated);
    }
}
