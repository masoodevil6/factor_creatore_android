package com.gogCompany.factorsaz.Activities.Home;

import android.view.animation.Animation;

import com.gogCompany.factorsaz.Activities.Splash.ISplashContract;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IHomeContract {

    interface HomeView extends BaseView {

    }

    interface HomePresenter extends BasePresenter<IHomeContract.HomeView> {
        void goToLoginActivity();
    }

}
