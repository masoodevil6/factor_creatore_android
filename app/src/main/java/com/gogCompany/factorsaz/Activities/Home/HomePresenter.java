package com.gogCompany.factorsaz.Activities.Home;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Image.ImageFactorFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Online.OnlineFactorsFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Offline.OfflineFactorsFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.ProfileFragment;
import com.gogCompany.factorsaz.Adapters.HomeViewPagerAdapter;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.R;

import Public.Variables;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

public class HomePresenter extends HomeModel implements IHomeContract.HomePresenter  {


    IntentBetweenActivity _intentBetweenActivity;

    HomeViewPagerAdapter _homeViewPagerAdapter;
    OfflineFactorsFragment _offlineFactorsFragment;
    OnlineFactorsFragment _onlineFactorsFragment;
    ImageFactorFragment imageFactorFragment;
    ProfileFragment profileFragment;

    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    public HomePresenter(Context context , Activity activity, FragmentManager fragmentManager , Lifecycle lifecycle){
        super(context);
        _context = context;
        _activity = activity;
        _fragmentManager = fragmentManager;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _homeViewPagerAdapter = new HomeViewPagerAdapter(_fragmentManager , lifecycle);
    }

    @Override
    public void onAttach(IHomeContract.HomeView view) {
        _view = view;

        readyFragmentsTab();
    }

    @Override
    public void goToListUnitsActivity() {
        _intentBetweenActivity.goToListUnitsActivity();
    }

    @Override
    public void goToListStoresActivity() {
        _intentBetweenActivity.goToListStoresActivity();
    }

    @Override
    public void goToListFormsActivity() {
        _intentBetweenActivity.goToListFormsActivity();
    }

    @Override
    public void goToAboutUs() {
        _intentBetweenActivity.goToAboutUsActivity();
    }

    @Override
    public void goToSite() {
        _intentBetweenActivity.goToUrl(Variables.Web);
    }

    @Override
    public void goToLoginActivity() {
        if (ClientEmail.equals("")){
            _intentBetweenActivity.goToLoginActivityForResult(_activity);
        }
    }

    @Override
    public void getResultLoginActivity(int requestCode, int resultCode) {
        if (requestCode == Variables.REQUEST_CODE_LOGIN_ACTIVITY && resultCode == Activity.RESULT_OK){
            _view.readyItemMainMenu();
            _view.readyItemDrawerMenus();
            _onlineFactorsFragment.onSelectFragment();
        }
    }

    @Override
    public void goToListSubscribeActivity() {
        _intentBetweenActivity.goToListSubscribesActivity();
    }

    @Override
    public void logoutClient() {
        exitFromPanelClient();
        _view.readyItemMainMenu();
        _onlineFactorsFragment.onSelectFragment();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                _view.readyItemDrawerMenus();
            }
        }, 1000);
    }

    @Override
    public void goToAddNewFactor() {
        _intentBetweenActivity.goToAddFactorActivityForResult(0  , 0 , _activity);
    }


    private void readyFragmentsTab() {
        ///fragments
        _offlineFactorsFragment = new OfflineFactorsFragment(new OfflineFactorsFragment.OnGetFunc() {
            @Override
            public void gotoAddFactor() {
                goToAddNewFactor();
            }
        });
        _onlineFactorsFragment = new OnlineFactorsFragment(new OnlineFactorsFragment.OnGetFunc() {
            @Override
            public void onUnauthenticated() {
                _view.readyItemDrawerMenus();
                _view.readyItemMainMenu();
            }

            @Override
            public void gotoLogin() {
                goToLoginActivity();
            }

            @Override
            public void gotoAddFactor() {
                goToAddNewFactor();
            }
        });
        imageFactorFragment = new ImageFactorFragment();
        profileFragment = new ProfileFragment();
        ///pager
        _homeViewPagerAdapter.addFragmentInList(_offlineFactorsFragment);
        _homeViewPagerAdapter.addFragmentInList(_onlineFactorsFragment);
        _homeViewPagerAdapter.addFragmentInList(imageFactorFragment);
        _homeViewPagerAdapter.addFragmentInList(profileFragment);
        ///view
        _view.setupTabLayoutAndPagerAdapter(_homeViewPagerAdapter);
    }


    @Override
    public boolean goToOfflineFactorsFragment() {
        if (true){
            showTabSelected(0);
            return true;
        }
        return false;
    }

    @Override
    public boolean goToOnlineFactorsFragment() {
        if (true){
            showTabSelected(1);
            _onlineFactorsFragment.onSelectFragment();
            return true;
        }
        return false;
    }

    @Override
    public boolean goToImageFactorsFragment() {
        if (true){
            showTabSelected(2);
            return true;
        }
        return false;
    }

    @Override
    public boolean goToProfileFragment() {
        if (true){
            showTabSelected(3);
            return true;
        }
        return false;
    }


    @Override
    public void showTabSelected(int tabNum) {
        int grey = _context.getResources().getColor(R.color.white);
        int blue = _context.getResources().getColor(R.color.SecondaryColor);

        FragmentTransaction fragmentTransaction = _fragmentManager.beginTransaction();
        fragmentTransaction.commit();

        _view.getDataItemTabFragment(tabNum , grey , blue);
    }


    @Override
    public void getResultInfoFactorActivity(int requestCode, int resultCode , Intent data) {
        if (requestCode == Variables.REQUEST_CODE_ADD_FACTOR_ACTIVITY && resultCode == Activity.RESULT_OK){
            _offlineFactorsFragment.getOfflineFactor();
            _intentBetweenActivity.goToAddFactorActivityForResult(data.getExtras().getLong("factorId") , 0 , _activity);
        }
    }

    @Override
    public void onRequestPermissionsResultInFragmentOnlineFactor(int requestCode, String[] permissions, int[] grantResults) {
        if ((requestCode == Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_FACTOR_FRAGMENT)){
            _onlineFactorsFragment.onRequestPermissionsResultInFragment(requestCode , permissions , grantResults);
        }
    }

    @Override
    public void getResultSelectedImageFactor(int requestCode, int resultCode, @Nullable Intent data) {
        if ((requestCode == Variables.REQUEST_CODE_CHOOSE_LOGO_FACTOR_FILE || requestCode == Variables.REQUEST_CODE_CHOOSE_MOHR_FACTOR_FILE) && resultCode == Activity.RESULT_OK){
            imageFactorFragment.getResultSelectedImageFactor(requestCode , resultCode , data);
        }
    }

    @Override
    public void onRequestPermissionsResultInFragmentImageFactor(int requestCode, String[] permissions, int[] grantResults) {
        if ((requestCode == Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_LOGO || requestCode == Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_MOHR)){
            imageFactorFragment.onRequestPermissionsResultInFragment(requestCode , permissions , grantResults);
        }
    }


    @Override
    public void onDetach() {
        _view= null;
    }



}
