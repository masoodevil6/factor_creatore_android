package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.ListPurchases;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;

import java.util.ArrayList;

import Public.Helpers;
import Retrofit.APIs.IApiClientCafeBazaarPurchaseRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Orders.OrderModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListPurchasesModel extends BaseModel {

    IListPurchasesContract.ListPurchasesPanelView _view;
    IApiClientCafeBazaarPurchaseRequest _apiClientCafeBazaarPurchaseRequest;

    Context _context;
    public ListPurchasesModel(Context context) {
        super(context);

        this._context = context;
        this._apiClientCafeBazaarPurchaseRequest = NetworkContext.ApiClientCafeBazaarPurchaseRequest(context);
    }

    protected void setOnGetListPurchaseClient(String resNumSearch ,int page , IPublicCallBackResponse publicCallBackResponse){
        if (Helpers.isInternetConnection(_context)){
            _apiClientCafeBazaarPurchaseRequest.getListPurchase(page , resNumSearch).enqueue(new Callback<ListResultRequestModel<PhoneStorePurchaseModel>>() {
                @Override
                public void onResponse(Call<ListResultRequestModel<PhoneStorePurchaseModel>> call, Response<ListResultRequestModel<PhoneStorePurchaseModel>> response) {
                    if (response.code() == 200 && _view != null){
                        if (response.body() != null){
                            ListResultRequestModel<PhoneStorePurchaseModel> data = response.body();
                            publicCallBackResponse.onGetData(data.getData() , data.isExistNextPage());
                        }
                        else {
                            publicCallBackResponse.onGetData(new ArrayList<>(), false);
                        }
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            publicCallBackResponse.onErrorUnauthenticated(Helpers.getUnauthenticatedResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ListResultRequestModel<PhoneStorePurchaseModel>> call, Throwable t) {
                    if (_view != null){
                        publicCallBackResponse.onGetError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                publicCallBackResponse.onGetError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }

}
