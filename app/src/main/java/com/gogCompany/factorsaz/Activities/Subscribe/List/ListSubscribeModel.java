package com.gogCompany.factorsaz.Activities.Subscribe.List;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;

import java.util.ArrayList;

import Public.Helpers;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListSubscribeModel extends BaseModel {

    IListSubscribeContract.ListSubscribeView _view;

    IApiPublicRequest _apiPublicRequest;
    IPublicCallBackResponse _publicCallBackResponse;

    Context _context;
    public ListSubscribeModel(Context context) {
        super(context);
        _context = context;

        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
    }

    public void setOnGetMoreSubscribeLoading(int page , IPublicCallBackResponse publicCallBackResponse) {
        _publicCallBackResponse = publicCallBackResponse;

        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.Subscribes(page).enqueue(new Callback<ListResultRequestModel<SubscribesModel>>() {
                @Override
                public void onResponse(Call<ListResultRequestModel<SubscribesModel>> call, Response<ListResultRequestModel<SubscribesModel>> response) {
                    if (_view != null){
                        if (response.body() != null){
                            ListResultRequestModel<SubscribesModel> data = response.body();
                            _publicCallBackResponse.onGetData(data.getData() , data.isExistNextPage());
                        }
                        else {
                            _publicCallBackResponse.onGetData(new ArrayList<>(), false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<ListResultRequestModel<SubscribesModel>> call, Throwable t) {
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

}
