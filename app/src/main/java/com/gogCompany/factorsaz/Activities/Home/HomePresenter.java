package com.gogCompany.factorsaz.Activities.Home;

import android.content.Context;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import static com.gogCompany.factorsaz.Core.G.ClientEmail;

public class HomePresenter implements IHomeContract.HomePresenter {

    IHomeContract.HomeView _view;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    public HomePresenter(Context context){
        _context = context;
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IHomeContract.HomeView view) {
        _view = view;
    }

    @Override
    public void goToLoginActivity() {
        if (ClientEmail.equals("")){
            _intentBetweenActivity.goToLoginActivity();
        }
    }


    @Override
    public void onDetach() {
        _view= null;
    }


}
