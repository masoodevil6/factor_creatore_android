package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiFormRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.FormCategoryModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoCheckFormFoCreateFactorRequestModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Retrofit.Models.CategoryAndForm.InfoFormRequestModel;
import Retrofit.Models.CategoryAndForm.ListFormsInCategoryRequestModel;
import Retrofit.Models.CategoryAndForm.ListInfoFormsRequestModel;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormFactorModel extends BaseModel {

    IFormFactorContract.FormFactorView _view;
    IApiFormRequest _apiFormRequest;
    IFactorRepository _factorRepository;

    OnReadyFormFactorData _onReadyFormFactorData;
    OnGetListFormCategoryData _onGetListFormCategoryData;
    OnGetFormCategoryData _onGetFormCategoryData;
    OnFinishSelectFormCategoryData _onFinishSelectFormCategoryData;

    Context _context;
    public FormFactorModel(Context context) {
        super(context);
        _context = context;

        _factorRepository = LocalContext.factorRepository(context);
        _apiFormRequest = NetworkContext.ApiFormRequest(context);
    }

    protected void setOnReadyFormFactorData(long factorId , OnReadyFormFactorData onReadyFormFactorData) {
        _onReadyFormFactorData = onReadyFormFactorData;

        long formId = _factorRepository.GetFormFactor(factorId);
        if (Helpers.isInternetConnection(_context)){
            _apiFormRequest.ListInfoForms(formId).enqueue(new Callback<ListInfoFormsRequestModel>() {
                @Override
                public void onResponse(Call<ListInfoFormsRequestModel> call, Response<ListInfoFormsRequestModel> response) {
                    if (_view != null){
                        if (response.code() == 200 && _view != null){
                            ListInfoFormsRequestModel data = response.body();
                            List<FormCategoryModel> formCategories = data.getFormCategories();
                            List<FormModel> forms = data.getForms();
                            InfoFormModel infoFormSelected = data.getInfoFormSelected();
                            FormModel formSelected = data.getFormSelected();
                            long formCategoryIdSelected = data.getFormCategoryIdSelected();
                            _onReadyFormFactorData.onGetData(formCategories , forms , infoFormSelected , formSelected , formCategoryIdSelected);
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            _onReadyFormFactorData.onError(Helpers.getUnauthenticatedResponse(_context) , false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<ListInfoFormsRequestModel> call, Throwable t) {
                    if (_view != null){
                        _onReadyFormFactorData.onError(Helpers.getPublicErrorResponse(_context) , true );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onReadyFormFactorData.onError(Helpers.getPublicErrorNotExistInternet(_context) , true );
            }
        }
    }

    protected void setOnGetListFormCategoryData(long categoryId , OnGetListFormCategoryData onGetFormCategoryData) {
        _onGetListFormCategoryData = onGetFormCategoryData;
        if (Helpers.isInternetConnection(_context)){
            _apiFormRequest.ListFormsInCategory(categoryId).enqueue(new Callback<ListFormsInCategoryRequestModel>() {
                @Override
                public void onResponse(Call<ListFormsInCategoryRequestModel> call, Response<ListFormsInCategoryRequestModel> response) {
                    if (_view != null){
                        if (response.code() == 200 && _view != null){
                            ListFormsInCategoryRequestModel data = response.body();
                            List<FormModel> forms = data.getForms();
                            InfoFormModel infoFormSelected = data.getInfoFormSelected();
                            FormModel formSelected = data.getFormSelected();
                            long formCategoryIdSelected = data.getFormCategoryIdSelected();
                            _onGetListFormCategoryData.onGetData(forms , infoFormSelected , formSelected , formCategoryIdSelected);
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            _onGetListFormCategoryData.onError(Helpers.getUnauthenticatedResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ListFormsInCategoryRequestModel> call, Throwable t) {
                    if (_view != null){
                        _onGetListFormCategoryData.onError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetListFormCategoryData.onError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }
    }

    protected void setOnGetFormCategoryData( long formId ,OnGetFormCategoryData onGetFormCategoryData) {
        _onGetFormCategoryData = onGetFormCategoryData;
        if (Helpers.isInternetConnection(_context)){
            _apiFormRequest.InfoForm(formId).enqueue(new Callback<InfoFormRequestModel>() {
                @Override
                public void onResponse(Call<InfoFormRequestModel> call, Response<InfoFormRequestModel> response) {
                    if (_view != null){
                        if (response.code() == 200 && _view != null){
                            InfoFormRequestModel data = response.body();
                            InfoFormModel infoFormSelected = data.getInfoFormSelected();
                            FormModel formSelected = data.getFormSelected();
                            _onGetFormCategoryData.onGetData(infoFormSelected , formSelected);
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            _onGetFormCategoryData.onError(Helpers.getUnauthenticatedResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<InfoFormRequestModel> call, Throwable t) {
                    if (_view != null){
                        _onGetFormCategoryData.onError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onGetFormCategoryData.onError(Helpers.getPublicErrorNotExistInternet(_context) );
            }
        }
    }

    protected void setOnFinishSelectFormCategoryData(long factorId ,long formId ,OnFinishSelectFormCategoryData onFinishSelectFormCategoryData) {
        _onFinishSelectFormCategoryData = onFinishSelectFormCategoryData;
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
                            _onFinishSelectFormCategoryData.onGetData(route  , data.getSlug() , formModel);
                        }
                        else if (response.code() == 401){
                            exitFromPanelClient();
                            _onFinishSelectFormCategoryData.onError(Helpers.getUnauthenticatedResponse(_context) , false);
                        }
                    }
                }

                @Override
                public void onFailure(Call<InfoCheckFormFoCreateFactorRequestModel> call, Throwable t) {
                    if (_view != null){
                        _onFinishSelectFormCategoryData.onError(Helpers.getPublicErrorResponse(_context) , true);
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onFinishSelectFormCategoryData.onError(Helpers.getPublicErrorNotExistInternet(_context) , true);
            }
        }
    }




    public interface OnReadyFormFactorData{
        void onGetData(List<FormCategoryModel> formCategories , List<FormModel> forms , InfoFormModel infoFormSelected , FormModel formSelected  ,  long formCategoryIdSelected );
        void onError(String errorMsg , boolean  Unauthenticated);
    }

    public interface OnGetListFormCategoryData {
        void onGetData(List<FormModel> forms , InfoFormModel infoFormSelected , FormModel formSelected  ,  long formCategoryIdSelected );
        void onError(String errorMsg );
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
