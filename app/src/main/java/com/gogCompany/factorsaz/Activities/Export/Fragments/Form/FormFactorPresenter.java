package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.app.Activity;
import android.content.Context;

public class FormFactorPresenter extends FormFactorModel implements IFormFactorContract.FormFactorPresenter {

    IFormFactorContract.FormFactorView _view;

    Context _context;
    Activity _activity;
    public FormFactorPresenter(Context context, Activity activity) {
        super(context);
        _context = context;
        _activity = activity;

    }

    @Override
    public void onAttach(IFormFactorContract.FormFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
