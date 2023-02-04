package com.gogCompany.factorsaz.Activities.Home;

import android.view.animation.Animation;

import com.gogCompany.factorsaz.Activities.Splash.ISplashContract;
import com.gogCompany.factorsaz.Adapters.HomeViewPagerAdapter;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IHomeContract {

    interface HomeView extends BaseView {
        void readyItemMainMenu();
        void readyItemDrawerMenus();

        void setupTabLayoutAndPagerAdapter(HomeViewPagerAdapter homeViewPagerAdapter);
        void getDataItemTabFragment(int tabNum , int ColorItemNotSelected , int ColorItemSelected);
    }

    interface HomePresenter extends BasePresenter<IHomeContract.HomeView> {
        void goToListUnitsActivity();
        void goToSite();
        void goToLoginActivity();
        void logoutClient();

        void goToAddNewFactor();

        boolean goToOnlineFactorsFragment();
        boolean goToOfflineFactorsFragment();
        void showTabSelected(int tabNum);
    }

}
