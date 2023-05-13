package com.gogCompany.factorsaz.Activities.Home;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import android.widget.TextView;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

import com.gogCompany.factorsaz.Adapters.HomeViewPagerAdapter;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFromSelected;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import Public.Variables;

public class HomeActivity extends AppCompatActivity
        implements IHomeContract.HomeView , NavigationView.OnNavigationItemSelectedListener  , View.OnClickListener  {

    private IHomeContract.HomePresenter _homePresenter;
    private DrawerLayout _drawerLayout;
    private Toolbar _toolbar;
    private NavigationView _navigationView;
    Menu _menuMain , _menuNav;
    ViewPager2 _viewPager;
    LinearLayout _itemTabOnlineFactor, _itemTabOfflineFactor, _itemTabImageFactor /*, _itemTabBasket*/ , _itemTabProfile;
    ImageView _imageTabOnlineFactor, _imageTabOfflineFactor , _imageTabImageFactor /*, _imageTabBasket*/ , _imageTabOProfile;
    TextView _textTabOnlineFactor, _textTabOfflineFactor , _textTabOImageFactor /*, _textTabBasket*/ , _textTabProfile;

    //CardView _btnAddFactor;
    FloatingActionButton _btnAddFactor;
    PopupWindow _mypopupWindow;

    String _tabDefault= Variables.tabOneOfflineFragment;
    String _textErrorMsg;
    String _orderResNum;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        getIntents();
        castViews();
        preparationTooBar();
        preparationDrawerLayout();

        preparationMVP();

        actionPage();
    }


    private void getIntents() {
        Bundle extras = getIntent().getExtras();
        if (extras != null){
            if (extras.containsKey("tab")){
                _tabDefault = extras.getString("tab" , "");
            }

            if (extras.containsKey("errorMsg")){
                _textErrorMsg = extras.getString("errorMsg" , "");
            }

            if (extras.containsKey("orderResNum")){
                _orderResNum = extras.getString("orderResNum" , "");
            }
        }
    }

    private void castViews() {
        _drawerLayout =(DrawerLayout) findViewById(R.id.drawerLayout_homeActivity);
        _toolbar = (Toolbar) findViewById(R.id.toolbar_homeActivity);
        _navigationView = (NavigationView) findViewById(R.id.NavigationView_homeActivity);
        _menuNav = _navigationView.getMenu();
        ReadyItemsDrawerMenu();

        _viewPager = (ViewPager2) findViewById(R.id.viewPager_homeActivity_fragments);

        _itemTabOnlineFactor = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabOnlineFactor);
        _imageTabOnlineFactor = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabOnlineFactor);
        _textTabOnlineFactor = (TextView) findViewById(R.id.textView_HomeActivity_itemTabOnlineFactor);

        _itemTabOfflineFactor = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabOfflineFactor);
        _imageTabOfflineFactor = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabOfflineFactor);
        _textTabOfflineFactor = (TextView) findViewById(R.id.textView_HomeActivity_itemTabOfflineFactor);

        _itemTabImageFactor = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabImageFactor);
        _imageTabImageFactor = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabOImageFactor);
        _textTabOImageFactor = (TextView) findViewById(R.id.textView_HomeActivity_itemTabImageFactor);

        /*_itemTabBasket = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabBasket);
        _imageTabBasket = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabBasket);
        _textTabBasket = (TextView) findViewById(R.id.textView_HomeActivity_itemTabBasket);*/

        _itemTabProfile = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabProfile);
        _imageTabOProfile = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabOProfile);
        _textTabProfile = (TextView) findViewById(R.id.textView_HomeActivity_itemTabProfile);

        //_btnAddFactor = (CardView) findViewById(R.id.cardView_homeActivity_btnAddFactor);
        _btnAddFactor = (FloatingActionButton) findViewById(R.id.floatActionButton_homeActivity_btnAddFactor);

    }


    private void actionPage() {
        _navigationView.setNavigationItemSelectedListener(this);

        _itemTabOnlineFactor.setOnClickListener(this);
        _itemTabOfflineFactor.setOnClickListener(this);
        _itemTabImageFactor.setOnClickListener(this);
        //_itemTabBasket.setOnClickListener(this);
        _itemTabProfile.setOnClickListener(this);

        _btnAddFactor.setOnClickListener(this);
    }

    private void preparationMVP() {
        _homePresenter = new HomePresenter(HomeActivity.this , this , getSupportFragmentManager() ,  getLifecycle() , _tabDefault , _textErrorMsg , _orderResNum);
        _homePresenter.onAttach(this);
    }

    private void preparationTooBar() {
        _toolbar.setTitle("");
        setSupportActionBar(_toolbar);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (_menuMain != null){
            ReadyItemsHeaderMenu();
        }
        if (_menuNav != null){
            ReadyItemsDrawerMenu();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar_home , menu);
        _menuMain = menu;
        ReadyItemsHeaderMenu();
        return true;
    }

    private void ReadyItemsHeaderMenu(){
        if (ClientEmail.equals("")){
            _menuMain.findItem(R.id.menu_toolbar_login).setVisible(true);
            _menuMain.findItem(R.id.menu_toolbar_panel).setVisible(false);
        }
        else {
            _menuMain.findItem(R.id.menu_toolbar_login).setVisible(false);
            _menuMain.findItem(R.id.menu_toolbar_panel).setVisible(true);
        }
    }

    private void ReadyItemsDrawerMenu(){
        if (ClientEmail.equals("")){
            _menuNav.setGroupVisible(R.id.menu_drawer_groupPanelClient , false);
            _menuNav.setGroupVisible(R.id.menu_drawer_groupLoginClient , true);
        }
        else {
            _menuNav.setGroupVisible(R.id.menu_drawer_groupPanelClient , true);
            _menuNav.setGroupVisible(R.id.menu_drawer_groupLoginClient , false);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @SuppressLint({"NonConstantResourceId", "ResourceType"})
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        switch (id){
            case R.id.menu_toolbar_login:
                _homePresenter.goToLoginActivity();
                return  true;

            case R.id.menu_toolbar_panel:
                if (ClientEmail.equals("")){
                    _homePresenter.goToLoginActivity();
                }
                else {
                    readyPopupWindowProfile();
                }
                return  true;
        }
        return  false;
    }


    private void readyPopupWindowProfile(){
        LayoutInflater inflater = (LayoutInflater) getApplicationContext().getSystemService(LAYOUT_INFLATER_SERVICE);
        View view = inflater.inflate(R.layout.custom_popup_menu_profile, null);

        _mypopupWindow= new PopupWindow(view, CardView.LayoutParams.WRAP_CONTENT , CardView.LayoutParams.WRAP_CONTENT, true);
        _mypopupWindow.showAsDropDown((View)findViewById(R.id.menu_toolbar_panel));
        _mypopupWindow.getContentView().setOnClickListener(this);

        view.findViewById(R.id.linearLayout_customPopupMenuProfile_personProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_factorsProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_imagesProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_storsProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_subscribeProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_ordersProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_commentProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_ticketProfile).setOnClickListener(this);
        view.findViewById(R.id.linearLayout_customPopupMenuProfile_messageProfile).setOnClickListener(this);

        view.findViewById(R.id.linearLayout_customPopupMenuProfile_logoutProfile).setOnClickListener(this);

    }




    private void preparationDrawerLayout() {

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                HomeActivity.this ,
                _drawerLayout ,
                _toolbar ,
                R.string.btnOpenDrawer ,
                R.string.btnCloseDrawer
        );
        _drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        _drawerLayout.closeDrawer(Gravity.RIGHT);
        int id = item.getItemId();
        switch (id){
            case R.id.menu_drawer_buySubscribe:
                _homePresenter.goToListSubscribeActivity();
                break;

            case R.id.menu_drawer_createFactor:
                _homePresenter.goToAddNewFactor();
                break;

            case R.id.menu_drawer_aboutUs:
                _homePresenter.goToAboutUs();
                break;

            case R.id.menu_drawer_site:
                _homePresenter.goToSite();
                break;

            case R.id.menu_drawer_rules:
                _homePresenter.goToRules();
                break;

            case R.id.menu_drawer_goToAddUnit:
                _homePresenter.goToListUnitsActivity();
                break;

            case R.id.menu_drawer_goToAddStores:
                _homePresenter.goToListStoresActivity();
                break;

            case R.id.menu_drawer_goToListForms:
                _homePresenter.goToListFormsActivity();
                break;

            case R.id.menu_drawer_goToCommentActivity:
                _homePresenter.goToListCommentsActivity();
                break;

            case R.id.menu_drawer_goToLoginClient:
                _homePresenter.goToLoginActivity();
                break;

            case R.id.menu_drawer_goToProfileClient:
                _homePresenter.goToPanelClient(Variables.profilePersonPanel);
                break;

            case R.id.menu_drawer_goFactorsClient:
                selectedTab(Variables.tabTwoOnlineFragment);
                break;

            case R.id.menu_drawer_logoutClient:
                _homePresenter.logoutClient();
                break;


        }
        return true;
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.linearLayout_HomeActivity_itemTabOfflineFactor:
                selectedTab(Variables.tabOneOfflineFragment);
                break;
            case R.id.linearLayout_HomeActivity_itemTabOnlineFactor:
                selectedTab(Variables.tabTwoOnlineFragment);
                break;
            case R.id.linearLayout_HomeActivity_itemTabImageFactor:
                selectedTab(Variables.tabThreeImageFragment);
                break;
            /*case R.id.linearLayout_HomeActivity_itemTabBasket:
                selectedTab(Variables.tabFourBasketFragment);
                break;*/
            case R.id.linearLayout_HomeActivity_itemTabProfile:
                selectedTab(Variables.tabFiveProfileFragment);
                break;

            /*case R.id.cardView_homeActivity_btnAddFactor:
                _homePresenter.goToAddNewFactor();
                break;*/
            case R.id.floatActionButton_homeActivity_btnAddFactor:
                _homePresenter.goToAddNewFactor();
                break;


            case R.id.linearLayout_customPopupMenuProfile_personProfile:
                _homePresenter.goToPanelClient(Variables.profilePersonPanel);
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_factorsProfile:
                selectedTab(Variables.tabTwoOnlineFragment);
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_imagesProfile:
                selectedTab(Variables.tabThreeImageFragment);
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_storsProfile:
                _homePresenter.goToListStoresActivity();
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_subscribeProfile:
                _homePresenter.goToPanelClient(Variables.profileSubscribePanel);
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_ordersProfile:
                _homePresenter.goToPanelClient(Variables.profileOrderPanel);
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_commentProfile:
                _homePresenter.goToPanelClient(Variables.profileCommandPanel);
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_ticketProfile:
                _homePresenter.goToPanelClient(Variables.profileTicketPanel);
                _mypopupWindow.dismiss();
                break;
            case R.id.linearLayout_customPopupMenuProfile_messageProfile:
                _homePresenter.goToPanelClient(Variables.profileMessagePanel);
                _mypopupWindow.dismiss();
                break;

            case R.id.linearLayout_customPopupMenuProfile_logoutProfile:
                _homePresenter.logoutClient();
                _mypopupWindow.dismiss();
                break;
        }

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        _homePresenter.getResultInfoFactorActivity(requestCode , resultCode , data);
        _homePresenter.getResultSelectedImageFactor(requestCode , resultCode , data);
        _homePresenter.getResultSmsReceiverAuth(requestCode , resultCode , data);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        _homePresenter.onRequestPermissionsResultInFragmentOnlineFactor(requestCode , permissions , grantResults);
        _homePresenter.onRequestPermissionsResultInFragmentImageFactor(requestCode , permissions , grantResults);
    }

    @Override
    public void readyItemMainMenu() {
        ReadyItemsHeaderMenu();
    }

    @Override
    public void readyItemDrawerMenus() {
        ReadyItemsDrawerMenu();
    }




    @Override
    public void setupTabLayoutAndPagerAdapter(HomeViewPagerAdapter homeViewPagerAdapter) {
        _viewPager.setAdapter(homeViewPagerAdapter);
        _viewPager.setUserInputEnabled(false);
        if (_homePresenter.goToOfflineFactorsFragment()){
            selectedTab(Variables.tabOneOfflineFragment);
        }
        else if (_homePresenter.goToOnlineFactorsFragment()){
            selectedTab(Variables.tabTwoOnlineFragment);
        }
        else if (_homePresenter.goToImageFactorsFragment()){
            selectedTab(Variables.tabThreeImageFragment);
        }
        /*else if (_homePresenter.goToBasketFragment()){
            selectedTab(Variables.tabFourBasketFragment);
        }*/
        else if (_homePresenter.goToProfileFragment()){
            selectedTab(Variables.tabFiveProfileFragment);
        }
    }


    @Override
    public void selectedTab(String tabName){
        selectedTab(tabName , true);
    }

    @Override
    public void selectedTab(String tabName, boolean setTabNum ){
        int tabNum = _homePresenter.getTabNumSelected(tabName);
        if (setTabNum){
            _homePresenter.setTabNumSelected(tabNum);
        }
        _homePresenter.resetClientPanelsToMainPanel();
        _viewPager.setCurrentItem(tabNum , false);
        _homePresenter.showTabSelected(tabName);
    }



    @Override
    public void getDataItemTabFragment(String tabName, int ColorItemNotSelected, int ColorItemSelected) {
        _imageTabOnlineFactor.setColorFilter(ColorItemNotSelected);
        _imageTabOfflineFactor.setColorFilter(ColorItemNotSelected);
        _imageTabImageFactor.setColorFilter(ColorItemNotSelected);
        //_imageTabBasket.setColorFilter(ColorItemNotSelected);
        _imageTabOProfile.setColorFilter(ColorItemNotSelected);

        _textTabOfflineFactor.setTextColor(ColorItemNotSelected);
        _textTabOnlineFactor.setTextColor(ColorItemNotSelected);
        _textTabOImageFactor.setTextColor(ColorItemNotSelected);
        //_textTabBasket.setTextColor(ColorItemNotSelected);
        _textTabProfile.setTextColor(ColorItemNotSelected);



        switch (tabName){
            case Variables.tabOneOfflineFragment:
                _textTabOfflineFactor.setTextColor(ColorItemSelected);
                _imageTabOfflineFactor.setColorFilter(ColorItemSelected);
                break;
            case Variables.tabTwoOnlineFragment:
                _textTabOnlineFactor.setTextColor(ColorItemSelected);
                _imageTabOnlineFactor.setColorFilter(ColorItemSelected);
                break;
            case Variables.tabThreeImageFragment:
                _textTabOImageFactor.setTextColor(ColorItemSelected);
                _imageTabImageFactor.setColorFilter(ColorItemSelected);
                break;
            /*case Variables.tabFourBasketFragment:
                _textTabBasket.setTextColor(ColorItemSelected);
                _imageTabBasket.setColorFilter(ColorItemSelected);
                break;*/
            case Variables.tabFiveProfileFragment:
                _textTabProfile.setTextColor(ColorItemSelected);
                _imageTabOProfile.setColorFilter(ColorItemSelected);
                break;
        }

    }

    @Override
    protected void onDestroy() {
        _homePresenter.onDetach();
        super.onDestroy();
    }




    //// ==================



}