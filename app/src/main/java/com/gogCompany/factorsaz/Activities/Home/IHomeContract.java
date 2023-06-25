package com.gogCompany.factorsaz.Activities.Home;

import android.content.Intent;

import androidx.annotation.Nullable;

import com.gogCompany.factorsaz.Adapters.HomeViewPagerAdapter;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IHomeContract {

    interface HomeView extends BaseView {
        void readyItemMainMenu();
        void readyItemDrawerMenus();

        void selectedTab(String tabName );
        void selectedTab(String tabName , boolean setTabNum );

        void setupTabLayoutAndPagerAdapter(HomeViewPagerAdapter homeViewPagerAdapter);
        void getDataItemTabFragment(String tabName , int ColorItemNotSelected , int ColorItemSelected);

    }

    interface HomePresenter extends BasePresenter<IHomeContract.HomeView> {
        void goToLoginActivity();
        void getResultLoginActivity();


        void goToCommentPanelActivity();
        void goToMessagePanelActivity();
        void goToPersonPanelActivity();
        void goToPurchasePanelActivity();
        void goToSubscribePanelActivity();
        void goToTicketPanelActivity();



        void goToListSubscribeActivity();
        void goToListUnitsActivity();
        void goToListStoresActivity();
        void goToListFormsActivity();
        void goToListCommentsActivity();

        void goToAboutUsActivity();
        void goToSiteUrl();
        void goToRulesActivity();

        void goToAddNewFactor();

        void logoutClient();


        boolean goToOnlineFactorsFragment();
        boolean goToOfflineFactorsFragment();
        boolean goToImageFactorsFragment();
        //boolean goToBasketFragment();
        boolean goToProfileFragment();

        void resetClientPanelsToMainPanel();

        int getTabNumSelected(String tabName);
        void setTabNumSelected(int tabNum);

        void showTabSelected(String tabName);


        void getResultInfoFactorActivity(int requestCode , int resultCode , @Nullable Intent intent);
        void onRequestPermissionsResultInFragmentOnlineFactor(int requestCode, String[] permissions, int[] grantResults);

        void getResultSelectedImageFactor(int requestCode, int resultCode, @Nullable Intent data);
        void onRequestPermissionsResultInFragmentImageFactor(int requestCode, String[] permissions, int[] grantResults);

        void getResultSmsReceiverAuth(int requestCode, int resultCode, @Nullable Intent data);

    }




}
