package com.gogCompany.factorsaz.Activities.Login.Fragments.Confirm;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Login.CheckTokenAndEmailModel;
import Retrofit.Models.Login.ConfirmLoginClientModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ConfirmLoginModel extends BaseModel {

    private IApiLoginRequest _apiLoginRequest;
    OnSendConfirmDataClient _onSendConfirmDataClient;
    Context _context;
    public ConfirmLoginModel(Context context){
        super(context);
        _context = context;
        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
    }

    protected void setOnSendConfirmDataClient(String token , String otpCode , OnSendConfirmDataClient onSendConfirmDataClient){
        _onSendConfirmDataClient = onSendConfirmDataClient;

        _apiLoginRequest.ConfirmLoginClient("Bearer " + token , otpCode).enqueue(new Callback<ConfirmLoginClientModel>() {
            @Override
            public void onResponse(Call<ConfirmLoginClientModel> call, Response<ConfirmLoginClientModel> response) {
                ConfirmLoginClientModel result = response.body();
                if (result!= null && result.isStatus() && result.isValid()){
                    setupDataLogin(result.getInputLogin() , token);
                    _onSendConfirmDataClient.onRegisterFinish();
                }
                else if (result!= null){
                    _onSendConfirmDataClient.onError(result.getMsg());
                }
                else{
                    _onSendConfirmDataClient.onError(Helpers.getPublicErrorResponse(_context));
                }
            }

            @Override
            public void onFailure(Call<ConfirmLoginClientModel> call, Throwable t) {
                _onSendConfirmDataClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        });
    }

    public interface OnSendConfirmDataClient{
        void onRegisterFinish();
        void onError(String errorMsg);
    }



    ////

}
