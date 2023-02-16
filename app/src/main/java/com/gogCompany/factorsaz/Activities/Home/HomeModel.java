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

    Context _context;
    public HomeModel(Context context) {
        super(context);
        _context = context;

    }


}
