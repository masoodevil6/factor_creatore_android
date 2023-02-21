package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiClientRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.FactorAndProduct.UserFactorModel;
import Retrofit.Models.Person.PersonInfo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PersonPanelModel extends BaseModel {

    IPersonPanelContract.PersonPanelView _view;
    IApiClientRequest _apiClientRequest;

    OnGetInfoClient _onGetInfoClient;
    OnSetInfoClient _onSetInfoClient;

    OnSetClientPhone _onSetClientPhone;
    OnSetClientPhoneCode _onSetClientPhoneCode;

    OnSetClientEmail _onSetClientEmail;
    OnSetClientEmailCode _onSetClientEmailCode;

    String phone;
    String phoneToken;
    String email;
    String emailToken;


    Context _context;
    public PersonPanelModel(Context context) {
        super(context);
        _context = context;

        _apiClientRequest = NetworkContext.ApiClientRequest(context);
    }

    protected void setOnGetInfoClient(OnGetInfoClient onGetInfoClient) {
        _onGetInfoClient = onGetInfoClient;

        if (Helpers.isInternetConnection(_context)){
            _apiClientRequest.getUserInfo().enqueue(new Callback<PersonInfo>() {
                @Override
                public void onResponse(Call<PersonInfo> call, Response<PersonInfo> response) {
                    if (response.code() == 200 && _view != null){
                        _onGetInfoClient.onGetInfo(response.body());
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onGetInfoClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<PersonInfo> call, Throwable t) {
                    if (_view != null){
                        _onGetInfoClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetInfoClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    protected void setOnSetInfoClient(String clientName , String clientFamily , OnSetInfoClient onSetInfoClient) {
        _onSetInfoClient = onSetInfoClient;

        if (Helpers.isInternetConnection(_context)){
            PersonInfo personInfo = new PersonInfo();
            personInfo.setClientName(clientName);
            personInfo.setClientFamily(clientFamily);

            _apiClientRequest.setUserInfo(personInfo).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null){
                        _onSetInfoClient.onResult(response.body());
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onSetInfoClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onSetInfoClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onSetInfoClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }


    protected void setOnSetClientPhone(String clientPhone ,OnSetClientPhone onSetClientPhone) {
        _onSetClientPhone = onSetClientPhone;
        if (Helpers.isInternetConnection(_context)){
            _apiClientRequest.sendCodeVerifyPhone(clientPhone).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null){
                        phone = clientPhone;
                        phoneToken = response.body();
                        _onSetClientPhone.onGetSuccess();
                    }
                    else if (response.code() == 404){
                        _onSetClientPhone.onError(_context.getString(R.string.Errors_notNotValidFormatInput) , false );
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onSetClientPhone.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onSetClientPhone.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onSetClientPhone.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    protected void setOnSetClientPhoneCode(String code , OnSetClientPhoneCode onSetClientPhoneCode) {
        _onSetClientPhoneCode = onSetClientPhoneCode;
        if (Helpers.isInternetConnection(_context)){
            _apiClientRequest.verifyCode(phoneToken , code).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null){
                        _onSetClientPhoneCode.onGetSuccess(phone , response.body() );
                        //phone = "";
                        //phoneToken = "";
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onSetClientPhoneCode.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onSetClientPhoneCode.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onSetClientPhoneCode.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    protected void setOnSetClientEmail(String clientEmail  , OnSetClientEmail onSetClientEmail) {
        _onSetClientEmail = onSetClientEmail;
        if (Helpers.isInternetConnection(_context)){
            _apiClientRequest.sendCodeVerifyEmail(clientEmail).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null ){
                        email = clientEmail;
                        emailToken = response.body();
                        _onSetClientEmail.onGetSuccess();
                    }
                    else if (response.code() == 404){
                        _onSetClientEmail.onError(_context.getString(R.string.Errors_notNotValidFormatInput) , false );
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onSetClientEmail.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onSetClientEmail.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onSetClientEmail.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    protected void setOnSetClientEmailCode(String code ,OnSetClientEmailCode onSetClientEmailCode) {
        _onSetClientEmailCode = onSetClientEmailCode;
        if (Helpers.isInternetConnection(_context)){
            _apiClientRequest.verifyCode(emailToken , code).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (response.code() == 200 && _view != null){
                        _onSetClientEmailCode.onGetSuccess(email , response.body() );
                        email = "";
                        emailToken = "";
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            _onSetClientEmailCode.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onSetClientEmailCode.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onSetClientEmailCode.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }


    //// ===========
    public interface OnGetInfoClient {
        void onGetInfo(PersonInfo personInfo);
        void onError(String errorMsg , boolean Unauthenticated);
    }

    public interface OnSetInfoClient {
        void onResult(String result);
        void onError(String errorMsg , boolean Unauthenticated);
    }

    //// ===========
    public interface OnSetClientPhone {
        void onGetSuccess();
        void onError(String errorMsg , boolean Unauthenticated);
    }

    public interface OnSetClientPhoneCode {
        void onGetSuccess(String phone , String msg);
        void onError(String errorMsg , boolean Unauthenticated);
    }

    //// ===========
    public interface OnSetClientEmail {
        void onGetSuccess();
        void onError(String errorMsg , boolean Unauthenticated);
    }

    public interface OnSetClientEmailCode {
        void onGetSuccess(String email , String msg);
        void onError(String errorMsg , boolean Unauthenticated);
    }


}
