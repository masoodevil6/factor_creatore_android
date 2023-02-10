package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.app.Activity;
import android.content.Context;

import com.gogCompany.factorsaz.Activities.Product.ProductModel;


public class ProfileContract extends ProductModel implements IProfileFragment.ProfilePresenter {

    IProfileFragment.ProfileView _view;

    Context _context;
    Activity _activity;
    public ProfileContract(Context context, Activity activity) {
        super(context);
        _context = context;
        _activity = activity;
    }


    @Override
    public void onAttach(IProfileFragment.ProfileView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
