package com.gogCompany.factorsaz.Activities.Splash;

import android.content.Context;

public class SplashPresenter extends SplashModel
        implements ISplashContract.SplashPresenter {

    ISplashContract.SplashView _view;
    public SplashPresenter(Context context){
        super(context);

    }


    @Override
    public void onAttach(ISplashContract.SplashView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view= null;
    }
}
