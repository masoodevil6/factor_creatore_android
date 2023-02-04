package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import android.content.Context;
import android.view.View;

public class OfflineFactorPresenter extends OfflineFactorsModel implements IOfflineFactorsContract.OfflineFactorPresenter {

    IOfflineFactorsContract.OfflineFactorView _view;

    Context _context;
    public OfflineFactorPresenter(Context context) {
        super(context);
        _context = context;
    }

    @Override
    public void onAttach(IOfflineFactorsContract.OfflineFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
