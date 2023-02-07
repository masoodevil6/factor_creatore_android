package com.gogCompany.factorsaz.Activities.Login.Fragments.Register;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Splash.SplashModel;
import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.APIs.IApiLoginRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Login.CheckTokenAndEmailModel;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterLoginModel extends BaseModel {

    private IApiLoginRequest _apiLoginRequest;
    IRegisterLoginContract.RegisterLoginView _view;

    OnSendRegisterDataClient _onSendRegisterDataClient;
    Context _context;
    public RegisterLoginModel(Context context){
        super(context);
        _context = context;
        _apiLoginRequest = NetworkContext.ApiLoginRequest(context);
    }


    public void sendRegisterDataClient(String inputLogin , OnSendRegisterDataClient onSendRegisterDataClient){
        _onSendRegisterDataClient = onSendRegisterDataClient;

        if (Helpers.isInternetConnection(_context)){
            _apiLoginRequest.RegisterEmailOrPhoneClient(inputLogin).enqueue(new Callback<RegisterEmailOrPhoneClientModel>() {
                @Override
                public void onResponse(Call<RegisterEmailOrPhoneClientModel> call, Response<RegisterEmailOrPhoneClientModel> response) {
                    if (_view != null){
                        RegisterEmailOrPhoneClientModel result = response.body();

                        if (result!= null && result.isValid() && !result.getToken().equals("")){
                            _onSendRegisterDataClient.onRegisterFinish(result);
                        }
                        else if (result!= null){
                            _onSendRegisterDataClient.onError(result.getMsg());
                        }
                        else{
                            _onSendRegisterDataClient.onError(Helpers.getPublicErrorResponse(_context) );
                        }
                    }
                }

                @Override
                public void onFailure(Call<RegisterEmailOrPhoneClientModel> call, Throwable t) {
                    if (_view != null){
                        _onSendRegisterDataClient.onError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });

        }
        else {
            if (_view != null){
                _onSendRegisterDataClient.onError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }

    }



    public interface OnSendRegisterDataClient{
        void onRegisterFinish(RegisterEmailOrPhoneClientModel data );
        void onError(String errorMsg );
    }

}
