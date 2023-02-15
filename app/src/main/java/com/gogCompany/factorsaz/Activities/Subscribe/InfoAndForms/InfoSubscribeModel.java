package com.gogCompany.factorsaz.Activities.Subscribe.InfoAndForms;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import Room.Models.ProductUnitModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InfoSubscribeModel extends BaseModel {

    IInfoSubscribeContract.InfoSubscribeView _view;

    IApiPublicRequest _apiPublicRequest;
    IPublicCallBackResponse _publicCallBackResponse;
    OnGetSubscribe _onGetSubscribe;

    Context _context;
    public InfoSubscribeModel(Context context) {
        super(context);
        _context = context;

        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
    }


    protected void setOnGetSubscribe(String subscribeSlug , OnGetSubscribe onGetSubscribe) {
        _onGetSubscribe = onGetSubscribe;

        if (Helpers.isInternetConnection(_context)){

            _apiPublicRequest.Subscribe(subscribeSlug).enqueue(new Callback<SubscribesModel>() {
                @Override
                public void onResponse(Call<SubscribesModel> call, Response<SubscribesModel> response) {
                    if (_view != null && response.body() != null){
                        _onGetSubscribe.onGetInfoSubscribe(response.body());
                    }

                    else {
                        _onGetSubscribe.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }

                @Override
                public void onFailure(Call<SubscribesModel> call, Throwable t) {
                    if (_view != null){
                        _onGetSubscribe.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                _publicCallBackResponse.onGetError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }


    protected void setOnGetMoreFormLoading(String subscribeSlug  , int page , IPublicCallBackResponse publicCallBackResponse) {
        _publicCallBackResponse = publicCallBackResponse;

        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.Forms(subscribeSlug , page).enqueue(new Callback<ListResultRequestModel<FormModel>>() {
                @Override
                public void onResponse(Call<ListResultRequestModel<FormModel>> call, Response<ListResultRequestModel<FormModel>> response) {
                    if (_view != null && response.body() != null){
                        ListResultRequestModel<FormModel> data = response.body();
                        _publicCallBackResponse.onGetData(data.getData() , data.isExistNextPage());
                    }
                    else {
                        _publicCallBackResponse.onGetData(new ArrayList<>(), false);
                    }
                }

                @Override
                public void onFailure(Call<ListResultRequestModel<FormModel>> call, Throwable t) {
                    if (_view != null){
                        _publicCallBackResponse.onGetError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                _publicCallBackResponse.onGetError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }




    public interface OnGetSubscribe {
        void onGetInfoSubscribe(SubscribesModel subscribe);
        void onError(String errorMsg);
    }

}
