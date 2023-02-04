package com.gogCompany.factorsaz.Activities.InfoFactor;

import android.content.Context;

public class InfoFactorPresenter extends InfoFactorModel implements IInfoFactorContract.InfoFactorPresenter {

    IInfoFactorContract.InfoFactorView _view;

    Context _context;
    public InfoFactorPresenter(Context context) {
        super(context);
        _context = context;
    }

    @Override
    public void onAttach(IInfoFactorContract.InfoFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
