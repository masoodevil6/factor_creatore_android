package com.gogCompany.factorsaz.Activities.Home;

import android.content.Context;
import android.os.Handler;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;

import Public.Variables;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

public class HomePresenter extends HomeModel implements IHomeContract.HomePresenter {

    IHomeContract.HomeView _view;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    public HomePresenter(Context context){
        super(context);
        _context = context;
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IHomeContract.HomeView view) {
        _view = view;
    }

    @Override
    public void gotToSite() {
        _intentBetweenActivity.goToUrl(Variables.Web);
    }

    @Override
    public void goToLoginActivity() {
        if (ClientEmail.equals("")){
            _intentBetweenActivity.goToLoginActivity();
            _view.readyItemMainMenu();
            _view.readyItemDrawerMenus();
        }
    }

    @Override
    public void logoutClient() {
        exitFromPanelClient();
        _view.readyItemMainMenu();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                _view.readyItemDrawerMenus();
            }
        }, 1000);
    }


    @Override
    public void onDetach() {
        _view= null;
    }


}
