package com.gogCompany.factorsaz.Activities.Splash;

import android.content.Context;

import Retrofit.APIs.IApiFactorRequest;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.Context.NetworkContext;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Repositories.FactorRepository;

public class SplashModel {

    private IApiLoginRequest _apiLoginRequest;

    Context context;
    public SplashModel(Context context){
        this.context = context;
        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
    }




}
