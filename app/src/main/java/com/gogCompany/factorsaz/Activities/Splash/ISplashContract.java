package com.gogCompany.factorsaz.Activities.Splash;

import android.view.animation.Animation;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface ISplashContract {

    interface SplashView extends BaseView {
        void getAnimationLogo(Animation animation);
    }

    interface SplashPresenter extends BasePresenter<SplashView> {
        void createAnimationLogo();
    }

}
