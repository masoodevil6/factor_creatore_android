package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.io.IOException;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiFactorRequest;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CodeOff.CodeOffPublic;
import Retrofit.Models.FactorAndProduct.UserFactorModel;
import Room.Models.FactorModel;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OnlineFactorModel extends BaseModel {

    IOnlineFactorsContract.OnlineFactorView _view;
    IApiFactorRequest _apiFactorRequest;
    IApiPublicRequest _apiPublicRequest;



    Context _context;
    public OnlineFactorModel(Context context) {
        super(context);
        _context = context;

        _apiFactorRequest = NetworkContext.ApiFactorRequest(context);
        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
    }


    protected void setOnGetCodeOffPublicImage(OnGetCodeOffPublicImage onGetCodeOffPublicImage){
        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.CodeOffPublicImage().enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetCodeOffPublicImage.onGetCodeOff(response.body());
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {

                }
            });
        }
    }

    protected void setOnGetListFactorClient(String searchResNum , OnGetListFactorClient onGetListFactorClient){
        if (Helpers.isInternetConnection(_context)){
            _apiFactorRequest.SearchUserFactors(searchResNum).enqueue(new Callback<List<UserFactorModel>>() {
                @Override
                public void onResponse(Call<List<UserFactorModel>> call, Response<List<UserFactorModel>> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetListFactorClient.onGetFactor(response.body());
                        }
                        else if (response.code() == 401){
                            onGetListFactorClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<List<UserFactorModel>> call, Throwable t) {
                    if (_view != null){
                        onGetListFactorClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetListFactorClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    protected void setOnDeleteFactorClient(String deleteResNum ,  String searchResNum, OnDeleteFactorClient onDeleteFactorClient){
        if (Helpers.isInternetConnection(_context)){
            _apiFactorRequest.DeleteUserFactor(deleteResNum , searchResNum).enqueue(new Callback<List<UserFactorModel>>() {
                @Override
                public void onResponse(Call<List<UserFactorModel>> call, Response<List<UserFactorModel>> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onDeleteFactorClient.onGetFactor(response.body());
                        }
                        else if (response.code() == 401){
                            onDeleteFactorClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<List<UserFactorModel>> call, Throwable t) {
                    if (_view != null){
                        onDeleteFactorClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onDeleteFactorClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }





    public interface OnGetCodeOffPublicImage{
        void onGetCodeOff(String imageCodeOffPublic);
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
