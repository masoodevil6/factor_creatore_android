package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.io.IOException;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiFactorRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.FactorAndProduct.UserFactorModel;
import Room.Models.FactorModel;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OnlineFactorModel extends BaseModel {

    IOnlineFactorsContract.OnlineFactorView _view;
    IApiFactorRequest _apiFactorRequest;
    OnGetListFactorClient _onGetListFactorClient;
    OnDeleteFactorClient _onDeleteFactorClient;

    Context _context;
    public OnlineFactorModel(Context context) {
        super(context);
        _context = context;

        _apiFactorRequest = NetworkContext.ApiFactorRequest(context);
    }



    protected void setOnGetListFactorClient(String searchResNum , OnGetListFactorClient onGetListFactorClient){
        _onGetListFactorClient = onGetListFactorClient;

        if (Helpers.isInternetConnection(_context)){
            _apiFactorRequest.SearchUserFactors(searchResNum).enqueue(new Callback<List<UserFactorModel>>() {
                @Override
                public void onResponse(Call<List<UserFactorModel>> call, Response<List<UserFactorModel>> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            _onGetListFactorClient.onGetFactor(response.body());
                        }
                        else if (response.code() == 401){
                            _onGetListFactorClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<List<UserFactorModel>> call, Throwable t) {
                    if (_view != null){
                        _onGetListFactorClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetListFactorClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    protected void setOnDeleteFactorClient(String deleteResNum ,  String searchResNum, OnDeleteFactorClient onDeleteFactorClient){
        _onDeleteFactorClient = onDeleteFactorClient;

        if (Helpers.isInternetConnection(_context)){
            _apiFactorRequest.DeleteUserFactor(deleteResNum , searchResNum).enqueue(new Callback<List<UserFactorModel>>() {
                @Override
                public void onResponse(Call<List<UserFactorModel>> call, Response<List<UserFactorModel>> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            _onDeleteFactorClient.onGetFactor(response.body());
                        }
                        else if (response.code() == 401){
                            _onDeleteFactorClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<List<UserFactorModel>> call, Throwable t) {
                    if (_view != null){
                        _onDeleteFactorClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onDeleteFactorClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }






    public interface OnGetListFactorClient {
        void onGetFactor(List<UserFactorModel> factor);
        void onError(String errorMsg , boolean Unauthenticated);
    }

    public interface OnDeleteFactorClient {
        void onGetFactor(List<UserFactorModel> factor);
        void onError(String errorMsg , boolean Unauthenticated);
    }



}
