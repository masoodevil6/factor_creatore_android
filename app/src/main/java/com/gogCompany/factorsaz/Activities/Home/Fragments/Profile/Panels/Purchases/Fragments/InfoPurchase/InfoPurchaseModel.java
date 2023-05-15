package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.InfoPurchase;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder.InfoOrderModel;
import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.APIs.IApiClientCafeBazaarPurchaseRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Orders.ResultInfoOrderModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InfoPurchaseModel extends BaseModel {

    IInfoPurchaseContract.InfoPurchasePanelView _view;
    IApiClientCafeBazaarPurchaseRequest _apiClientCafeBazaarPurchaseRequest;

    Context _context;
    public InfoPurchaseModel(Context context) {
        super(context);

        this._context = context;
        this._apiClientCafeBazaarPurchaseRequest = NetworkContext.ApiClientCafeBazaarPurchaseRequest(context);
    }

    protected void setOnGetInfoPurchase(String purchaseResNum , OnGetInfoPurchase onGetInfoPurchase){
        if (Helpers.isInternetConnection(_context)){
            _apiClientCafeBazaarPurchaseRequest.getInfoPurchase(purchaseResNum).enqueue(new Callback<PhoneStorePurchaseModel>() {
                @Override
                public void onResponse(Call<PhoneStorePurchaseModel> call, Response<PhoneStorePurchaseModel> response) {
                    if (_view != null){
                        if (response.code() == 200 ){
                            onGetInfoPurchase.onGetInfoPurchase(response.body() );
                        }
                        else if (response.code() == 404){
                            onGetInfoPurchase.notExistOrderError(_context.getString(R.string.Errors_notExistOrderInfo));
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            onGetInfoPurchase.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }

                }

                @Override
                public void onFailure(Call<PhoneStorePurchaseModel> call, Throwable t) {
                    if (_view != null){
                        onGetInfoPurchase.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetInfoPurchase.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }


    public interface OnGetInfoPurchase {
        void onGetInfoPurchase(PhoneStorePurchaseModel phoneStorePurchaseModel);
        void onError(String errorMsg , boolean Unauthenticated);
        void notExistOrderError(String errorMsg);
    }
}
