package com.gogCompany.factorsaz.Activities.Export.Fragments.Create;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Retrofit.APIs.IApiFormRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.CategoryAndForm.FormCategoryModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;

public class CreateFactorModel extends BaseModel {

    IApiFormRequest _apiFormRequest;
    IFactorRepository _factorRepository;
    OnFinishCreateFactor _onFinishCreateFactor;

    Context _context;
    public CreateFactorModel(Context context) {
        super(context);
        _context = context;

        _factorRepository = LocalContext.factorRepository(context);
        _apiFormRequest = NetworkContext.ApiFormRequest(context);
    }


    public void setOnFinishCreateFactor(OnFinishCreateFactor onFinishCreateFactor) {
        _onFinishCreateFactor = onFinishCreateFactor;


    }

    public interface OnFinishCreateFactor{
        void onSuccessFactorCreated(String resNum);
        void onError(String errorMsg);
    }
}
