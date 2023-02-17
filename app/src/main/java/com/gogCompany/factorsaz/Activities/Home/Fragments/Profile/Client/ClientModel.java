package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class ClientModel extends BaseModel {

    ClientContract.ClientView _view;

    Context _context;
    public ClientModel(Context context) {
        super(context);
        _context = context;
    }


}
