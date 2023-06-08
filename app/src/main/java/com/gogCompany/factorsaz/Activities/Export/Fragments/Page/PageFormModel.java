package com.gogCompany.factorsaz.Activities.Export.Fragments.Page;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Form.FormFactorModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import Public.Helpers;
import Retrofit.APIs.IApiFormRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoCheckFormFoCreateFactorRequestModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Retrofit.Models.CategoryAndForm.InfoFormRequestModel;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PageFormModel extends BaseModel {

    IPageFormContract.IPageFormView _view;

    IApiFormRequest _apiFormRequest;
    IFactorRepository _factorRepository;

    Context _context;
    public PageFormModel(Context context) {
        super(context);
        this._context = context;


        _factorRepository = LocalContext.factorRepository(context);
        _apiFormRequest = NetworkContext.ApiFormRequest(context);
    }




    protected void setOnGetFormCategoryData(long formId , OnGetFormCategoryData onGetFormCategoryData) {

        if (Helpers.isInternetConnection(_context)){
            _apiFormRequest.InfoForm(formId).enqueue(new Callback<InfoFormRequestModel>() {
                @Override
                public void onResponse(Call<InfoFormRequestModel> call, Response<InfoFormRequestModel> response) {
                    if (_view != null){
                        if (response.code() == 200 && _view != null){
                            InfoFormRequestModel data = response.body();
                            InfoFormModel infoFormSelected = data.getInfoFormSelected();
                            FormModel formSelected = data.getFormSelected();
                            onGetFormCategoryData.onGetData(infoFormSelected , formSelected);
                        }
                        else if (response.code() == 401){
                            onGetFormCategoryData.onError(Helpers.getUnauthenticatedResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<InfoFormRequestModel> call, Throwable t) {
                    if (_view != null){
                        onGetFormCategoryData.onError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetFormCategoryData.onError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }
    }

    protected void setOnFinishSelectFormCategoryData(long factorId , long formId , OnFinishSelectFormCategoryData onFinishSelectFormCategoryData) {
        if (Helpers.isInternetConnection(_context)){
            _apiFormRequest.CheckFormFoCreateFactorRequestModel(formId).enqueue(new Callback<InfoCheckFormFoCreateFactorRequestModel>() {
                @Override
                public void onResponse(Call<InfoCheckFormFoCreateFactorRequestModel> call, Response<InfoCheckFormFoCreateFactorRequestModel> response) {
                    if (_view != null){
                        if (response.code() == 200 && _view != null){
                            InfoCheckFormFoCreateFactorRequestModel data = response.body();
                            FormModel formModel = data.getForm();
                            String route = data.getRoute();
                            if (route.equals("") && formModel != null){
                                _factorRepository.SetFormFactor(factorId , formModel.getId());
                            }
                            onFinishSelectFormCategoryData.onGetData(route  , data.getSlug() , formModel);
                        }
                        else if (response.code() == 401){
                            onFinishSelectFormCategoryData.onError(Helpers.getUnauthenticatedResponse(_context) , false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<InfoCheckFormFoCreateFactorRequestModel> call, Throwable t) {
                    if (_view != null){
                        onFinishSelectFormCategoryData.onError(Helpers.getPublicErrorResponse(_context) , true);
                    }
                }
            });
        }
        else {
            if (_view != null){
                onFinishSelectFormCategoryData.onError(Helpers.getPublicErrorNotExistInternet(_context) , true);
            }
        }
    }



    public interface OnGetFormCategoryData{
        void onGetData(InfoFormModel infoFormSelected , FormModel formSelected);
        void onError(String errorMsg );
    }

    public interface OnFinishSelectFormCategoryData{
        void onGetData(String route , String slug , FormModel formSelected);
        void onError(String errorMsg , boolean  Unauthenticated);
    }
}
