package com.gogCompany.factorsaz.Activities.Home;

import android.content.Context;

public class HomePresenter implements IHomeContract.HomePresenter {

    IHomeContract.HomeView _view;
    Context _context;
    public HomePresenter(Context context){
        _context = context;
    }


    @Override
    public void onAttach(IHomeContract.HomeView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view= null;
    }
}
