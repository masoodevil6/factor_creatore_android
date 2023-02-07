package com.gogCompany.factorsaz.Activities.Login.Fragments.Confirm;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Login.CheckTokenAndEmailModel;
import Retrofit.Models.Login.ConfirmLoginClientModel;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ConfirmLoginModel extends BaseModel {

    private IApiLoginRequest _apiLoginRequest;
    IConfirmLoginContract.ConfirmLoginView _view;

    OnSendConfirmDataClient _onSendConfirmDataClient;
    OnReSendOtpCodeClient _onReSendOtpCodeClient;
    Context _context;
    public ConfirmLoginModel(Context context){
        super(context);
        _context = context;
        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
    }

    protected void setOnSendConfirmDataClient(String token , String otpCode , OnSendConfirmDataClient onSendConfirmDataClient){
        _onSendConfirmDataClient = onSendConfirmDataClient;

        if (Helpers.isInternetConnection(_context)){

            _apiLoginRequest.ConfirmLoginClient("Bearer " + token , otpCode).enqueue(new Callback<ConfirmLoginClientModel>() {
                @Override
                public void onResponse(Call<ConfirmLoginClientModel> call, Response<ConfirmLoginClientModel> response) {
                    if (_view != null){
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

                }

                @Override
                public void onFailure(Call<ConfirmLoginClientModel> call, Throwable t) {
                    if (_view != null){
                        _onSendConfirmDataClient.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });

        }
        else {
            if (_view != null){
                _onSendConfirmDataClient.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }

    }

    public interface OnSendConfirmDataClient{
        void onRegisterFinish();
        void onError(String errorMsg);
    }




    public void setOnReSendOtpCodeClient(String token ,OnReSendOtpCodeClient onReSendOtpCodeClient){
        _onReSendOtpCodeClient = onReSendOtpCodeClient;

        if (Helpers.isInternetConnection(_context)){

            _apiLoginRequest.ResendMessageTokenClientModel("Bearer " + token ).enqueue(new Callback<RegisterEmailOrPhoneClientModel>() {
                @Override
                public void onResponse(Call<RegisterEmailOrPhoneClientModel> call, Response<RegisterEmailOrPhoneClientModel> response) {
                    if (_view != null){
                        RegisterEmailOrPhoneClientModel result = response.body();
                        if (result!= null && result.isValid() && !result.getToken().equals("")){
                            _onReSendOtpCodeClient.onRegisterFinish(result);
                        }
                        else if (result!= null){
                            _onReSendOtpCodeClient.onError(result.getMsg());
                        }
                        else{
                            _onReSendOtpCodeClient.onError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<RegisterEmailOrPhoneClientModel> call, Throwable t) {
                    if (_view != null){
                        _onReSendOtpCodeClient.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });

        }
        else {
            if (_view != null){
                _onReSendOtpCodeClient.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }


    public interface OnReSendOtpCodeClient{
        void onRegisterFinish(RegisterEmailOrPhoneClientModel data);
        void onError(String errorMsg);
    }

}
