package com.gogCompany.factorsaz.Activities.Splash;

import android.content.Context;
import android.util.Log;

import com.gogCompany.factorsaz.Core.BaseModel;

import Public.Helpers;
import Public.Variables;
import Retrofit.APIs.IApiFactorRequest;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Login.CheckTokenAndEmailModel;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Repositories.FactorRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SplashModel extends BaseModel {

    ISplashContract.SplashView _view;

    private IApiLoginRequest _apiLoginRequest;
    OnGetStateLoginClient _onGetStateLoginClient;

    public SplashModel(Context context){
        super(context);
        checkInsertDefaultUnit();
        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
    }


    public void getStateLoginClient(OnGetStateLoginClient onGetStateLoginClient){
        _onGetStateLoginClient = onGetStateLoginClient;

        _apiLoginRequest.checkTokenAndEmail().enqueue(new Callback<CheckTokenAndEmailModel>() {
            @Override
            public void onResponse(Call<CheckTokenAndEmailModel> call, Response<CheckTokenAndEmailModel> response) {
                if (_view != null){
                    CheckTokenAndEmailModel result = response.body();
                    if (result!= null && result.isStatus() && result.isValid()){
                        setClientEmailConnected();
                    }
                    onGetStateLoginClient.onCheckedFinish();
                }
            }
            @Override
            public void onFailure(Call<CheckTokenAndEmailModel> call, Throwable t) {
                if (_view != null){
                    onGetStateLoginClient.onCheckedFinish();
                }
            }
        });
    }


    public interface OnGetStateLoginClient{
        void onCheckedFinish();
    }

}
