package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import android.content.Context;

public class OnlineFactorsPresenter extends OnlineFactorModel implements IOnlineFactorsContract.OnlineFactorPresenter {

    IOnlineFactorsContract.OnlineFactorView _view;

    Context _context;
    public OnlineFactorsPresenter(Context context){
        super(context);
        _context = context;
    }

    @Override
    public void onAttach(IOnlineFactorsContract.OnlineFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
