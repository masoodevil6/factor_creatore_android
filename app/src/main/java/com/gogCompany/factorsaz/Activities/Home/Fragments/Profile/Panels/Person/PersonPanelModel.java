package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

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

    Context _context;
    public PersonPanelModel(Context context) {
        super(context);
        _context = context;

        _apiClientRequest = NetworkContext.ApiSubscribeRequest(context);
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


    public void setOnSetInfoClient(String clientName , String clientFamily , OnSetInfoClient onSetInfoClient) {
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





    public interface OnGetInfoClient {
        void onGetInfo(PersonInfo personInfo);
        void onError(String errorMsg , boolean Unauthenticated);
    }

    public interface OnSetInfoClient {
        void onResult(String result);
        void onError(String errorMsg , boolean Unauthenticated);
    }
}
