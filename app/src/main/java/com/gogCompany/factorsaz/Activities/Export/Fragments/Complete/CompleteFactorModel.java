package com.gogCompany.factorsaz.Activities.Export.Fragments.Complete;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import Retrofit.APIs.IApiFactorRequest;
import Retrofit.Context.NetworkContext;

public class CompleteFactorModel extends BaseModel {

    ICompleteFactorContract.CompleteFactorView _view;

    Context _context;
    public CompleteFactorModel(Context context) {
        super(context);
        _context = context;
    }
}
