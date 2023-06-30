package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.APIs.IApiCafeBazaarPaymentRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Banks.ResultSubmitFinishPaymentModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;
import Retrofit.Models.PhoneStore.PurchaseInfoModel;
import ir.cafebazaar.poolakey.entity.PurchaseInfo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CompletePurchaseModel extends BaseModel {

    ICompletePurchasePresenter.CompletePurchaseContractView _view;
    IApiCafeBazaarPaymentRequest _apiCafeBazaarPaymentRequest;

    Context _context;
    public CompletePurchaseModel(Context context) {
        super(context);
        this._context = context;

        _apiCafeBazaarPaymentRequest = NetworkContext.ApiCafeBazaarPaymentRequest(context);
    }


    protected void setOnGetCompletePayment(PurchaseInfoModel purchaseInfoModel , OnGetCompletePayment onGetCompletePayment){
        if (Helpers.isInternetConnection(_context)){

            _apiCafeBazaarPaymentRequest.checkConsumptionPayment(purchaseInfoModel).enqueue(new Callback<PhoneStorePurchaseModel>() {
                @Override
                public void onResponse(Call<PhoneStorePurchaseModel> call, Response<PhoneStorePurchaseModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetCompletePayment.onGetResult(response.body());
                        }
                        else if (response.code() == 401){
                            onGetCompletePayment.onGetError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                        else{
                            onGetCompletePayment.onNotFindPayment(_context.getString(R.string.text_paymentActivity_errorNotExistPayment));
                        }
                    }
                }

                @Override
                public void onFailure(Call<PhoneStorePurchaseModel> call, Throwable t) {
                    if (_view != null){
                        onGetCompletePayment.onGetError(Helpers.getPublicErrorResponse(_context) , false);
                    }
                }
            });

        }
        else {
            if (_view != null){
                onGetCompletePayment.onGetError(Helpers.getPublicErrorNotExistInternet(_context) , false );
            }
        }
    }


    public interface OnGetCompletePayment{
        void onGetResult(PhoneStorePurchaseModel phoneStorePurchaseModel);
        void onNotFindPayment(String msg);
        void onGetError(String msg , boolean Unauthenticated);
    }
}
