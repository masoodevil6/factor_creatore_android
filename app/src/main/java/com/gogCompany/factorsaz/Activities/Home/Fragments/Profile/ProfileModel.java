package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class ProfileModel extends BaseModel {

    IProfileContract.ProfileView _view;

    Context _context;
    public ProfileModel(Context context) {
        super(context);
        _context = context;
    }
}
