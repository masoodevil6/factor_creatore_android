package com.gogCompany.factorsaz.Activities.Splash;

import android.content.Context;
import android.os.Build;
import android.util.Log;

import com.gogCompany.factorsaz.BuildConfig;
import com.gogCompany.factorsaz.Core.BaseModel;

import Public.Helpers;
import Public.Variables;
import Retrofit.APIs.IApiFactorRequest;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Login.CheckTokenAndEmailModel;
import Retrofit.Models.ReportCrashModel;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Repositories.FactorRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SplashModel extends BaseModel {

    ISplashContract.SplashView _view;

    private IApiLoginRequest _apiLoginRequest;

    public SplashModel(Context context){
        super(context);
        checkInsertDefaultUnit();
        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
    }


    public void getStateLoginClient(OnGetStateLoginClient onGetStateLoginClient){

        String report = getLastReportCrash();
        ReportCrashModel reportCrashModel = null;
        if (report != null && !report.equals("")){
            reportCrashModel = new ReportCrashModel();
            reportCrashModel.setAppVersionName(BuildConfig.VERSION_NAME);
            reportCrashModel.setAppVersionCode(String.valueOf(BuildConfig.VERSION_CODE));
            reportCrashModel.setDeviceModel(Build.DEVICE);
            reportCrashModel.setDeviceBrand( Build.BRAND);
            reportCrashModel.setDeviceId(String.valueOf(Build.ID));
            reportCrashModel.setAndroidVersionLevel(String.valueOf(android.os.Build.VERSION.SDK_INT));
            reportCrashModel.setReport(report);
        }

        Call<CheckTokenAndEmailModel> request;
        if (reportCrashModel != null){
            request = _apiLoginRequest.checkTokenAndEmail(reportCrashModel);
        }
        else {
            request = _apiLoginRequest.checkTokenAndEmail();
        }

        request.enqueue(new Callback<CheckTokenAndEmailModel>() {
            @Override
            public void onResponse(Call<CheckTokenAndEmailModel> call, Response<CheckTokenAndEmailModel> response) {
                if (_view != null){
                    CheckTokenAndEmailModel result = response.body();
                    if (result!= null && result.isStatus() && result.isValid()){
                        setClientEmailConnected();
                    }
                    removeLastReportCrash();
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
