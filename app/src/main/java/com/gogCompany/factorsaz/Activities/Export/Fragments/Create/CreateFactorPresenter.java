package com.gogCompany.factorsaz.Activities.Export.Fragments.Create;

import android.app.Activity;
import android.content.Context;

public class CreateFactorPresenter extends CreateFactorModel implements ICreateFactorContract.CreateFactorPresenter {

    ICreateFactorContract.CreateFactorView _view;

    Context _context;
    Activity _activity;
    public CreateFactorPresenter(Context context, Activity activity) {
        super(context);
        _context = context;
        _activity = activity;
    }

    @Override
    public void onAttach(ICreateFactorContract.CreateFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
