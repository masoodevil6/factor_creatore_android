package com.gogCompany.factorsaz.Activities.Home.Fragments.Basket;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.APIs.IApiOrderRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.FactorAndProduct.UserFactorModel;
import Retrofit.Models.Login.CheckTokenAndEmailModel;
import Retrofit.Models.Orders.ResultListBasketModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BasketModel extends BaseModel {

    IBasketContract.BasketContractView _view;
    IApiLoginRequest _apiLoginRequest;
    IApiOrderRequest _apiOrderRequest;

    Context _context;
    public BasketModel(Context context) {
        super(context);
        this._context = context;

        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
        _apiOrderRequest = NetworkContext.ApiOrderRequest(context);
    }




    protected void setOnGetListBasketClient(OnGetListBasketClient onGetListBasketClient){
        if (Helpers.isInternetConnection(_context)){
            _apiOrderRequest.getListBasket(getCookieBasket()).enqueue(new Callback<ResultListBasketModel>() {
                @Override
                public void onResponse(Call<ResultListBasketModel> call, Response<ResultListBasketModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetListBasketClient.onGetBasket(response.body());
                        }
                        else{
                            onGetListBasketClient.onError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultListBasketModel> call, Throwable t) {
                    if (_view != null){
                        onGetListBasketClient.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetListBasketClient.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }


    protected void setOnDeleteItemBasketClient(Long itemBasketId , OnGetListBasketClient onGetListBasketClient){
        if (Helpers.isInternetConnection(_context)){
            _apiOrderRequest.deleteFromBasket(getCookieBasket() , itemBasketId).enqueue(new Callback<ResultListBasketModel>() {
                @Override
                public void onResponse(Call<ResultListBasketModel> call, Response<ResultListBasketModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetListBasketClient.onGetBasket(response.body());
                        }
                        else{
                            onGetListBasketClient.onError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ResultListBasketModel> call, Throwable t) {
                    if (_view != null){
                        onGetListBasketClient.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetListBasketClient.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }


    protected void setOnCheckLoginClient(OnCheckLoginClient onCheckLoginClient){

        if (Helpers.isInternetConnection(_context)){
            _apiLoginRequest.checkTokenAndEmail().enqueue(new Callback<CheckTokenAndEmailModel>() {
                @Override
                public void onResponse(Call<CheckTokenAndEmailModel> call, Response<CheckTokenAndEmailModel> response) {
                    if (_view != null){
                        CheckTokenAndEmailModel result = response.body();
                        if (result!= null && result.isStatus() && result.isValid()){
                            onCheckLoginClient.onLoginSuccessClient();
                        }
                        else {
                            onCheckLoginClient.onLoginFailedClient(_context.getString(R.string.textView_homeActivity_titleErrorNotLoginForPayment));
                        }
                    }
                }
                @Override
                public void onFailure(Call<CheckTokenAndEmailModel> call, Throwable t) {
                    if (_view != null){
                        onCheckLoginClient.onGetError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                onCheckLoginClient.onGetError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }



    public interface OnGetListBasketClient {
        void onGetBasket(ResultListBasketModel resultListBasketModel);
        void onError(String errorMsg);
    }

    public interface OnCheckLoginClient{
        void onLoginSuccessClient();
        void onLoginFailedClient(String msg);
        void onGetError(String errorMsg);
    }

}
