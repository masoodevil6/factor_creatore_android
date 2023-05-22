package com.gogCompany.factorsaz.Activities.Home;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Basket.BasketFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Image.ImageFactorFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Online.OnlineFactorsFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Offline.OfflineFactorsFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.ProfileFragment;
import com.gogCompany.factorsaz.Adapters.HomeViewPagerAdapter;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class HomePresenter extends HomeModel implements IHomeContract.HomePresenter  {


    IntentBetweenActivity _intentBetweenActivity;

    HomeViewPagerAdapter _homeViewPagerAdapter;
    OfflineFactorsFragment _offlineFactorsFragment;
    OnlineFactorsFragment _onlineFactorsFragment;
    ImageFactorFragment _imageFactorFragment;
    //BasketFragment _basketFragment;
    ProfileFragment _profileFragment;

    int tabNumSelected=0;


    Context _context;
    String _orderResNum;
    Activity _activity;
    FragmentManager _fragmentManager;
    String _tabDefault;
    String _textErrorMsg;
    public HomePresenter(Context context , Activity activity, FragmentManager fragmentManager , Lifecycle lifecycle ,  String tabDefault ,  String textErrorMsg , String orderResNum){
        super(context);
        _context = context;
        _activity = activity;
        _fragmentManager = fragmentManager;
        _tabDefault = tabDefault;
        _textErrorMsg = textErrorMsg;
        _orderResNum = orderResNum;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _homeViewPagerAdapter = new HomeViewPagerAdapter(_fragmentManager , lifecycle);
    }

    @Override
    public void onAttach(IHomeContract.HomeView view) {
        _view = view;

        //_view.hideFormSelected();
        readyFragmentsTab();
    }





    @Override
    public void goToListUnitsActivity() {
        if (_view != null){
            _intentBetweenActivity.goToListUnitsActivity();
        }
    }

    @Override
    public void goToListStoresActivity() {
        if (_view != null){
            _intentBetweenActivity.goToListStoresActivity();
        }
    }

    @Override
    public void goToListFormsActivity() {
        if (_view != null){
            _intentBetweenActivity.goToListFormsActivity();
        }
    }

    @Override
    public void goToListCommentsActivity() {
        if (_view != null){
            _intentBetweenActivity.goToListCommentActivity();
        }
    }

    @Override
    public void goToAboutUsActivity() {
        if (_view != null){
            _intentBetweenActivity.goToAboutUsActivity();
        }
    }

    @Override
    public void goToSiteUrl() {
        if (_view != null){
            _intentBetweenActivity.goToUrl(Variables.Web);
        }
    }

    @Override
    public void goToRulesActivity() {
        if (_view != null){
            _intentBetweenActivity.goToRuleActivity();
        }
    }


    @Override
    public void goToLoginActivity() {
        if (_view != null){
            if (!checkLoginClient()){
                goToLoginFragmentWithError("");
            }
        }
    }

    @Override
    public void getResultLoginActivity() {
        if (_view != null){
            _view.readyItemMainMenu();
            _view.readyItemDrawerMenus();
            //_onlineFactorsFragment.onSelectFragment();
        }
    }

    @Override
    public void logoutClient() {
        if (_view != null){
            exitFromPanelClient();
            _view.readyItemMainMenu();
            checkAttachFragment();
            //_onlineFactorsFragment.onSelectFragment();
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    _view.readyItemDrawerMenus();
                }
            }, 1000);
        }
    }



    @Override
    public void goToListSubscribeActivity() {
        if (_view != null){
            _intentBetweenActivity.goToListSubscribesActivity();
        }
    }


    @Override
    public void goToAddNewFactor() {
        if (_view != null){
            _intentBetweenActivity.goToAddFactorActivityForResult(0  , 0 , _activity);
        }
    }






    @Override
    public void goToPanelClient(String panelName) {
        if (_view != null){
            gotoPanelFragmentClient(panelName);
        }
    }


    private void readyFragmentsTab() {
        if (_view != null){
            ///fragments
            _offlineFactorsFragment = new OfflineFactorsFragment(new OfflineFactorsFragment.OnGetFunc() {
                @Override
                public void gotoAddFactor() {
                    goToAddNewFactor();
                }

                @Override
                public void getErrorAndGoToLoginFragment(String msgError) {
                    goToLoginFragmentWithError(msgError);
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

            _imageFactorFragment = new ImageFactorFragment();

        /*_basketFragment = new BasketFragment(new BasketFragment.OnGetFunc() {
            @Override
            public void gotoLogin(String msg) {
                goToLoginFragmentWithError(msg);
            }
        });*/

            _profileFragment = new ProfileFragment(_orderResNum , _textErrorMsg, new ProfileFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.readyItemDrawerMenus();
                    _view.readyItemMainMenu();
                }

                @Override
                public void loginSuccessClient() {
                    getResultLoginActivity();
                }

                @Override
                public void goToImageFragment() {
                    _view.selectedTab(Variables.tabThreeImageFragment);
                    showTabSelected(Variables.tabThreeImageFragment);
                }

                @Override
                public void goToFactorsFragment() {
                    _view.selectedTab(Variables.tabTwoOnlineFragment);
                    showTabSelected(Variables.tabTwoOnlineFragment);
                }

                @Override
                public void goToStoresFragment() {
                    goToListStoresActivity();
                }

                @Override
                public void goToUnitFragment() {
                    goToListUnitsActivity();
                }

                @Override
                public void logoutFromPanel() {
                    logoutClient();
                }

                @Override
                public void goToListSubscribe() {
                    goToListSubscribeActivity();
                }

                @Override
                public void goToAboutUs() {
                    goToAboutUsActivity();
                }

                @Override
                public void goToRules() {
                    goToRulesActivity();
                }

                @Override
                public void goToSite() {
                    goToSiteUrl();
                }
            });

            ///pager
            _homeViewPagerAdapter.addFragmentInList(_offlineFactorsFragment);
            _homeViewPagerAdapter.addFragmentInList(_onlineFactorsFragment);
            _homeViewPagerAdapter.addFragmentInList(_imageFactorFragment);
            //_homeViewPagerAdapter.addFragmentInList(_basketFragment);
            _homeViewPagerAdapter.addFragmentInList(_profileFragment);
            ///view
            _view.setupTabLayoutAndPagerAdapter(_homeViewPagerAdapter);
        }
    }


    @Override
    public boolean goToOfflineFactorsFragment() {
        if (_view != null){
            String tabOffline = Variables.tabOneOfflineFragment;
            if (_tabDefault.equals(tabOffline)){
                showTabSelected(tabOffline);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public boolean goToOnlineFactorsFragment() {
        if (_view != null){
            String tabOnline = Variables.tabTwoOnlineFragment;
            if (_tabDefault.equals(tabOnline)){
                showTabSelected(tabOnline);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public boolean goToImageFactorsFragment() {
        if (_view != null){
            String tabImage = Variables.tabThreeImageFragment;
            if (_tabDefault.equals(tabImage)){
                showTabSelected(tabImage);
                return true;
            }
            return false;
        }
        return false;
    }

    /*@Override
    public boolean goToBasketFragment() {
        if (_view != null){
            String tabBasket = Variables.tabFourBasketFragment;
            if (_tabDefault.equals(tabBasket)){
                showTabSelected(tabBasket);
                return true;
            }
            return false;
        }
        return false;
    }*/

    @Override
    public boolean goToProfileFragment() {
        if (_view != null){
            String tabProfile = Variables.tabFiveProfileFragment;
            if (_tabDefault.equals(tabProfile)){
                showTabSelected(tabProfile);
                return true;
            }
            return false;
        }
        return false;
    }


    @Override
    public void resetClientPanelsToMainPanel() {
        if (_view != null){
            if (_profileFragment != null){
                _profileFragment.resetClientPanelsToMainPanel();
            }
        }
    }




    private void checkAttachFragment(){
        if (_view != null){
            if (checkTabSelected()){
                _view.selectedTab(Variables.tabFiveProfileFragment);
                _profileFragment.checkAttachFragment();
            }
            else {
                _view.selectedTab(Variables.tabFiveProfileFragment);
                _profileFragment.setOnRunViewFragmentSelected(new IHomeContract.onRunViewFragmentSelected() {
                    @Override
                    public void onCompleteView() {
                        _profileFragment.checkAttachFragment();
                    }
                });
            }
        }
    }

    private void goToLoginFragmentWithError(String msgError){
        if (_view != null){
            if (checkTabSelected() ){
                _view.selectedTab(Variables.tabFiveProfileFragment);
                _profileFragment.resetLoginFragment(msgError);
            }
            else {
                _view.selectedTab(Variables.tabFiveProfileFragment);
                _profileFragment.setOnRunViewFragmentSelected(new IHomeContract.onRunViewFragmentSelected() {
                    @Override
                    public void onCompleteView() {
                        _profileFragment.resetLoginFragment(msgError);
                    }
                });
            }
        }
    }

    private void gotoPanelFragmentClient(String panelName){
        if (_view != null){
            if (checkTabSelected() ){
                _view.selectedTab(Variables.tabFiveProfileFragment);
                _profileFragment.gotoFragmentPanelSelected(panelName);
            }
            else {
                _view.selectedTab(Variables.tabFiveProfileFragment);
                _profileFragment.setOnRunViewFragmentSelected(new IHomeContract.onRunViewFragmentSelected() {
                    @Override
                    public void onCompleteView() {
                        _profileFragment.gotoFragmentPanelSelected(panelName);
                    }
                });
            }
        }
    }



    public boolean checkTabSelected(){
        if (_view != null){
            return tabNumSelected == getTabNumSelected(Variables.tabFiveProfileFragment);
        }
        return false;
    }

    @Override
    public int getTabNumSelected(String tabName){
        int tabNum = 0;
        if (_view != null){
            switch (tabName){
                case Variables.tabOneOfflineFragment:
                    tabNum = 0;
                    break;
                case Variables.tabTwoOnlineFragment:
                    tabNum = 1;
                    break;
                case Variables.tabThreeImageFragment:
                    tabNum = 2;
                    break;
            /*case Variables.tabFourBasketFragment:
                tabNum = 3;
                break;*/
                case Variables.tabFiveProfileFragment:
                    tabNum = 4;
                    break;
            }
        }
        return tabNum;
    }

    @Override
    public void setTabNumSelected(int tabNum){
        if (_view != null){
            tabNumSelected = tabNum;
        }
    }


    @Override
    public void showTabSelected(String tabName) {
        if (_view != null){
            int grey = _context.getResources().getColor(R.color.white);
            //int grey = _context.getResources().getColor(R.color.dark);
            int blue = _context.getResources().getColor(R.color.SecondaryColor);
            //int blue = _context.getResources().getColor(R.color.lightBlue_500);

            FragmentTransaction fragmentTransaction = _fragmentManager.beginTransaction();
            fragmentTransaction.commit();

            _view.getDataItemTabFragment(tabName , grey , blue);
        }
    }





    @Override
    public void getResultInfoFactorActivity(int requestCode, int resultCode , Intent data) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_FACTOR_ACTIVITY && resultCode == Activity.RESULT_OK){
                _offlineFactorsFragment.getOfflineFactor();
                _intentBetweenActivity.goToAddFactorActivityForResult(data.getExtras().getLong("factorId") , 0 , _activity);
            }
        }
    }

    @Override
    public void onRequestPermissionsResultInFragmentOnlineFactor(int requestCode, String[] permissions, int[] grantResults) {
        if (_view != null){
            if ((requestCode == Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_FACTOR_FRAGMENT)){
                _onlineFactorsFragment.onRequestPermissionsResultInFragment(requestCode , permissions , grantResults);
            }
        }
    }

    @Override
    public void getResultSelectedImageFactor(int requestCode, int resultCode, @Nullable Intent data) {
        if (_view != null){
            if ((requestCode == Variables.REQUEST_CODE_CHOOSE_LOGO_FACTOR_FILE || requestCode == Variables.REQUEST_CODE_CHOOSE_MOHR_FACTOR_FILE) && resultCode == Activity.RESULT_OK){
                _imageFactorFragment.getResultSelectedImageFactor(requestCode , resultCode , data);
            }
        }
    }

    @Override
    public void onRequestPermissionsResultInFragmentImageFactor(int requestCode, String[] permissions, int[] grantResults) {
        if (_view != null){
            if ((requestCode == Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_LOGO || requestCode == Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_MOHR)){
                _imageFactorFragment.onRequestPermissionsResultInFragment(requestCode , permissions , grantResults);
            }
        }
    }

    @Override
    public void getResultSmsReceiverAuth(int requestCode, int resultCode, @Nullable Intent data) {
        if (_view != null){
            if ((requestCode == Variables.ResultSmsBroadcastReceiver)){
                _profileFragment.getOnActivityResultSmsReceiver(requestCode , resultCode , data);
            }
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view= null;
        }
    }



}
