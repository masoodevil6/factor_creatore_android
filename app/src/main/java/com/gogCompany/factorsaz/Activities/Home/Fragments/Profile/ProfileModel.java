package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginModel;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register.RegisterLoginModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import Public.Helpers;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Login.ConfirmLoginClientModel;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileModel extends BaseModel {

    IProfileContract.ProfileView _view;
    IApiLoginRequest _apiLoginRequest;

    Context _context;
    public ProfileModel(Context context) {
        super(context);
        _context = context;
        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
    }




    public void sendRegisterDataClient(String inputLogin , RegisterLoginModel.OnSendRegisterDataClient onSendRegisterDataClient){
        if (Helpers.isInternetConnection(_context)){
            exitFromPanelClient();
            _apiLoginRequest.RegisterEmailOrPhoneClient(inputLogin).enqueue(new Callback<RegisterEmailOrPhoneClientModel>() {
                @Override
                public void onResponse(Call<RegisterEmailOrPhoneClientModel> call, Response<RegisterEmailOrPhoneClientModel> response) {
                    if (_view != null){
                        RegisterEmailOrPhoneClientModel result = response.body();

                        if (result!= null && result.isValid() && !result.getToken().equals("")){
                            onSendRegisterDataClient.onRegisterFinish(result);
                        }
                        else if (result!= null){
                            onSendRegisterDataClient.onError(result.getMsg());
                        }
                        else{
                            onSendRegisterDataClient.onError(Helpers.getPublicErrorResponse(_context) );
                        }
                    }
                }

                @Override
                public void onFailure(Call<RegisterEmailOrPhoneClientModel> call, Throwable t) {
                    if (_view != null){
                        onSendRegisterDataClient.onError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });

        }
        else {
            if (_view != null){
                onSendRegisterDataClient.onError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }

    }



    protected void setOnSendConfirmDataClient(String token , String otpCode , ConfirmLoginModel.OnSendConfirmDataClient onSendConfirmDataClient){

        if (Helpers.isInternetConnection(_context)){

            _apiLoginRequest.ConfirmLoginClient("Bearer " + token , otpCode).enqueue(new Callback<ConfirmLoginClientModel>() {
                @Override
                public void onResponse(Call<ConfirmLoginClientModel> call, Response<ConfirmLoginClientModel> response) {
                    if (_view != null){
                        ConfirmLoginClientModel result = response.body();
                        if (result!= null && result.isStatus() && result.isValid()){
                            setupDataLogin(result.getInputLogin() , token);
                            onSendConfirmDataClient.onRegisterFinish();
                        }
                        else if (result!= null){
                            onSendConfirmDataClient.onError(result.getMsg());
                        }
                        else{
                            onSendConfirmDataClient.onError(Helpers.getPublicErrorResponse(_context));
                        }
                    }

                }

                @Override
                public void onFailure(Call<ConfirmLoginClientModel> call, Throwable t) {
                    if (_view != null){
                        onSendConfirmDataClient.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });

        }
        else {
            if (_view != null){
                onSendConfirmDataClient.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }

    }



    public void setOnReSendOtpCodeClient(String token , ConfirmLoginModel.OnReSendOtpCodeClient onReSendOtpCodeClient){

        if (Helpers.isInternetConnection(_context)){

            _apiLoginRequest.ResendMessageTokenClientModel("Bearer " + token ).enqueue(new Callback<RegisterEmailOrPhoneClientModel>() {
                @Override
                public void onResponse(Call<RegisterEmailOrPhoneClientModel> call, Response<RegisterEmailOrPhoneClientModel> response) {
                    if (_view != null){
                        RegisterEmailOrPhoneClientModel result = response.body();
                        if (result!= null && result.isValid() && !result.getToken().equals("")){
                            onReSendOtpCodeClient.onRegisterFinish(result);
                        }
                        else if (result!= null){
                            onReSendOtpCodeClient.onError(result.getMsg());
                        }
                        else{
                            onReSendOtpCodeClient.onError(Helpers.getPublicErrorResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<RegisterEmailOrPhoneClientModel> call, Throwable t) {
                    if (_view != null){
                        onReSendOtpCodeClient.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });

        }
        else {
            if (_view != null){
                onReSendOtpCodeClient.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }










    public interface OnSendRegisterDataClient{
        void onRegisterFinish(RegisterEmailOrPhoneClientModel data );
        void onError(String errorMsg );
    }


    public interface OnReSendOtpCodeClient{
        void onRegisterFinish(RegisterEmailOrPhoneClientModel data);
        void onError(String errorMsg);
    }


    public interface OnSendConfirmDataClient{
        void onRegisterFinish();
        void onError(String errorMsg);
    }

}
