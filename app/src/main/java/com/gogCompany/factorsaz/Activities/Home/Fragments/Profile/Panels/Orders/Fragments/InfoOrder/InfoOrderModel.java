package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiClientOrderRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Orders.ResultInfoOrderModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InfoOrderModel extends BaseModel {

    IInfoOrderContract.InfoOrderPanelView _view;

    IApiClientOrderRequest _apiClientOrderRequest;

    Context _context;
    public InfoOrderModel(Context context) {
        super(context);
        this._context = context;

        _apiClientOrderRequest = NetworkContext.ApiClientOrderRequest(context);
    }


    protected void setOnGetInfoOrder(String orderResNum , OnGetInfoOrder onGetInfoOrder){
        if (Helpers.isInternetConnection(_context)){
            _apiClientOrderRequest.getInfoOrder(orderResNum).enqueue(new Callback<ResultInfoOrderModel>() {
                @Override
                public void onResponse(Call<ResultInfoOrderModel> call, Response<ResultInfoOrderModel> response) {
                    if (response.code() == 200 && _view != null){
                        onGetInfoOrder.onGetListSubscribes(response.body() );
                    }
                    else if (response.code() == 404){
                        onGetInfoOrder.notExistOrderError(_context.getString(R.string.Errors_notExistOrderInfo));
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            onGetInfoOrder.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultInfoOrderModel> call, Throwable t) {
                    if (_view != null){
                        onGetInfoOrder.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetInfoOrder.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }


    public interface OnGetInfoOrder {
        void onGetListSubscribes(ResultInfoOrderModel infoOrderModel);
        void onError(String errorMsg , boolean Unauthenticated);
        void notExistOrderError(String errorMsg);
    }

}
