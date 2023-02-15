package com.gogCompany.factorsaz.Activities.Home;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.FormCategoryModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Retrofit.Models.CategoryAndForm.ListInfoFormsRequestModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeModel extends BaseModel {

    IHomeContract.HomeView _view;

    IApiPublicRequest _apiPublicRequest;
    OnGetFormsSelected _onGetFormsSelected;

    Context _context;
    public HomeModel(Context context) {
        super(context);
        _context = context;

        _apiPublicRequest = NetworkContext.ApiPublicRequest(context);
    }

    protected void setOnGetFormsSelected(OnGetFormsSelected onGetFormsSelected) {
        _onGetFormsSelected = onGetFormsSelected;

        if (Helpers.isInternetConnection(_context)){
            _apiPublicRequest.FormsSelected().enqueue(new Callback<List<FormModel>>() {
                @Override
                public void onResponse(Call<List<FormModel>> call, Response<List<FormModel>> response) {
                    if (_view != null){
                        _onGetFormsSelected.onGetInfoAboutUs(response.body());
                    }
                }

                @Override
                public void onFailure(Call<List<FormModel>> call, Throwable t) {
                    if (_view != null){
                        _onGetFormsSelected.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetFormsSelected.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }

    public interface OnGetFormsSelected {
        void onGetInfoAboutUs(List<FormModel> listForms);
        void onError(String errorMsg);
    }
}
