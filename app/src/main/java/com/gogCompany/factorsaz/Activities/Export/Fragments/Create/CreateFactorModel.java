package com.gogCompany.factorsaz.Activities.Export.Fragments.Create;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiFactorRequest;
import Retrofit.APIs.IApiFormRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.FormCategoryModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Retrofit.Models.CategoryAndForm.ListInfoFormsRequestModel;
import Retrofit.Models.TemplateFactor.TemplateDataFactor;
import Retrofit.Models.TemplateFactor.TemplateFactorModel;
import Retrofit.Models.TemplateFactor.TemplateProductsFactorModel;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.FactorWithProductsModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateFactorModel extends BaseModel {

    ICreateFactorContract.CreateFactorView _view;

    IApiFactorRequest _apiFactorRequest;
    IFactorRepository _factorRepository;
    OnFinishCreateFactor _onFinishCreateFactor;
    OnGetDataFactorSelected _onGetDataFactorSelected;

    Context _context;
    public CreateFactorModel(Context context) {
        super(context);
        _context = context;

        _factorRepository = LocalContext.factorRepository(context);
        _apiFactorRequest = NetworkContext.ApiFactorRequest(context);
    }



    public void setOnGetDataFactorSelected(long factorId , OnGetDataFactorSelected onGetDataFactorSelected) {
        _onGetDataFactorSelected = onGetDataFactorSelected;
        try {
            FactorWithProductsModel info = _factorRepository.GetInfoFactor(factorId);
            _onGetDataFactorSelected.onGetFactorAndProduct(info.factor , info.products);
        }
        catch (Exception e){
            _onGetDataFactorSelected.onError(Helpers.getPublicErrorResponse(_context));
        }
    }



    public void setOnFinishCreateFactor( FactorModel factor , List<FactorProductModel> products ,String imageLogoEncoded , String imageMohrEncoded , String pageSize , OnFinishCreateFactor onFinishCreateFactor) {
        _onFinishCreateFactor = onFinishCreateFactor;
        if (Helpers.isInternetConnection(_context)){
            TemplateDataFactor templateDataFactor = setTemplateFactorData(factor , products , imageLogoEncoded , imageMohrEncoded , pageSize);
            _apiFactorRequest.RequestCreateFactor(templateDataFactor).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            String resNum = response.body();
                            if (!resNum.equals("")){
                                _onFinishCreateFactor.onSuccessFactorCreated(resNum);
                            }
                            else {
                                _onFinishCreateFactor.onError(Helpers.getPublicErrorResponse(_context));
                            }
                        }
                        else if (response.code() == 401){
                            _onFinishCreateFactor.onError(Helpers.getUnauthenticatedResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    if (_view != null){
                        _onFinishCreateFactor.onError(Helpers.getPublicErrorResponse(_context));
                    }
                }
            });
        }
        else {
            if (_view != null){
                _onFinishCreateFactor.onError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }




    public interface OnGetDataFactorSelected{
        void onGetFactorAndProduct(FactorModel factor, List<FactorProductModel> products);
        void onError(String errorMsg);
    }

    public interface OnFinishCreateFactor{
        void onSuccessFactorCreated(String resNum);
        void onError(String errorMsg);
    }



    private TemplateDataFactor setTemplateFactorData( FactorModel factor , List<FactorProductModel> products ,String imageLogoEncoded , String imageMohrEncoded , String pageSize ){
        if (_view != null){

            TemplateDataFactor templateDataFactor = new TemplateDataFactor();
            templateDataFactor.setLogo(imageLogoEncoded);
            templateDataFactor.setMohr(imageMohrEncoded);

            List<TemplateProductsFactorModel> listProducts =new ArrayList<>();
            for (FactorProductModel itemProduct: products) {
                TemplateProductsFactorModel product = new TemplateProductsFactorModel();
                product.setName(itemProduct.getFactorProductName());
                product.setNum(itemProduct.getFactorProductNum());
                product.setUnit(itemProduct.getFactorProductUnit());
                product.setOff(itemProduct.getFactorProductOff());
                product.setPrice(itemProduct.getFactorProductPrice());
                listProducts.add(product);
            }

            TemplateFactorModel templateFactorModel = new TemplateFactorModel();
            templateFactorModel.setDescription(factor.getFactorDescription());
            templateFactorModel.setForm_id(factor.getFormId());
            templateFactorModel.setSize(pageSize);

            if (factor.getFactorStoreName() != null){
                templateFactorModel.setStore_name(factor.getFactorStoreName());
            }
            else {
                templateFactorModel.setStore_name("");
            }

            if (factor.getFactorStorePhone() != null){
                templateFactorModel.setStore_phone(factor.getFactorStorePhone());
            }
            else {
                templateFactorModel.setStore_phone("");
            }

            if (factor.getFactorStoreAddress() != null){
                templateFactorModel.setStore_address(factor.getFactorStoreAddress());
            }
            else {
                templateFactorModel.setStore_address("");
            }

            templateFactorModel.setCustomer_name(factor.getFactorCustomerName());
            templateFactorModel.setCustomer_phone(factor.getFactorCustomerPhone());
            templateFactorModel.setCustomer_address(factor.getFactorCustomerAddress());
            templateFactorModel.setProducts(listProducts);

            templateDataFactor.setFactor_template(templateFactorModel);

            return  templateDataFactor;
        }

        return null;
    }

}
