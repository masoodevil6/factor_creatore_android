package com.gogCompany.factorsaz.Activities.AboutUs;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.ArrayList;

import Public.Helpers;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Subscribes.SubscribesModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AboutUsModel extends BaseModel {

    IAboutUsContract.AboutUsView _view;
    IApiPublicRequest _apiPublicRequest;
    OnGetAboutUs _onGetAboutUs;

    Context _context;
    public AboutUsModel(Context context) {
        super(context);
        _context = context;

        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
    }

    protected void setOnGetAboutUs(OnGetAboutUs onGetAboutUs) {
        _onGetAboutUs = onGetAboutUs;

        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.AboutUsInfo().enqueue(new Callback<Retrofit.Models.AboutUs.AboutUsModel>() {
                @Override
                public void onResponse(Call<Retrofit.Models.AboutUs.AboutUsModel> call, Response<Retrofit.Models.AboutUs.AboutUsModel> response) {
                    if (_view != null){
                        _onGetAboutUs.onGetInfoAboutUs(response.body());
                    }
                }

                @Override
                public void onFailure(Call<Retrofit.Models.AboutUs.AboutUsModel> call, Throwable t) {
                    if (_view != null){
                        _onGetAboutUs.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetAboutUs.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }

    public interface OnGetAboutUs {
        void onGetInfoAboutUs(Retrofit.Models.AboutUs.AboutUsModel aboutUsModel);
        void onError(String errorMsg);
    }
}
