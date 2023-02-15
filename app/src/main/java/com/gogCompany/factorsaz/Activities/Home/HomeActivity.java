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
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

import com.gogCompany.factorsaz.Adapters.HomeViewPagerAdapter;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFromSelected;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

public class HomeActivity extends AppCompatActivity
        implements IHomeContract.HomeView , NavigationView.OnNavigationItemSelectedListener  , View.OnClickListener  {

    private IHomeContract.HomePresenter _homePresenter;
    private DrawerLayout _drawerLayout;
    private Toolbar _toolbar;
    private NavigationView _navigationView;
    Menu _menuMain , _menuNav;
    ViewPager2 _viewPager;
    LinearLayout _itemTabOnlineFactor, _itemTabOfflineFactor, _itemTabImageFactor , _itemTabProfile;
    ImageView _imageTabOnlineFactor, _imageTabOfflineFactor , _imageTabImageFactor , _imageTabOProfile;
    TextView _textTabOnlineFactor, _textTabOfflineFactor , _textTabOImageFactor , _textTabProfile;
    FloatingActionButton _btnAddFactor;
    CardView _FormListFormSelected;
    RecyclerView _listFormSelected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        castViews();
        preparationTooBar();
        preparationDrawerLayout();

        preparationMVP();

        actionPage();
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
        _itemTabProfile = (LinearLayout) findViewById(R.id.linearLayout_HomeActivity_itemTabProfile);
        _imageTabOProfile = (ImageView) findViewById(R.id.imageView_HomeActivity_itemTabOProfile);
        _textTabProfile = (TextView) findViewById(R.id.textView_HomeActivity_itemTabProfile);

        _btnAddFactor = (FloatingActionButton) findViewById(R.id.floatActionButton_homeActivity_btnAddFactor);

        _FormListFormSelected = (CardView) findViewById(R.id.cardView_honeActivity_FormListFormSelected);
        _listFormSelected = (RecyclerView) findViewById(R.id.recyclerView_homeActivity_listFormSelected);
    }



    private void actionPage() {
        _navigationView.setNavigationItemSelectedListener(this);

        _itemTabOnlineFactor.setOnClickListener(this);
        _itemTabOfflineFactor.setOnClickListener(this);
        _itemTabImageFactor.setOnClickListener(this);
        _itemTabProfile.setOnClickListener(this);

        _btnAddFactor.setOnClickListener(this);
    }

    private void preparationMVP() {
        _homePresenter = new HomePresenter(HomeActivity.this , this , getSupportFragmentManager() ,  getLifecycle());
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

    @SuppressLint("NonConstantResourceId")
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

                }
                return  true;
        }
        return  false;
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

            case R.id.menu_drawer_goToAddUnit:
                _homePresenter.goToListUnitsActivity();
                break;

            case R.id.menu_drawer_goToAddStores:
                _homePresenter.goToListStoresActivity();
                break;

            case R.id.menu_drawer_goToListForms:
                _homePresenter.goToListFormsActivity();
                break;

            case R.id.menu_drawer_goToLoginClient:
                _homePresenter.goToLoginActivity();
                break;

            case R.id.menu_drawer_goToProfileClient:
                ////// ==============
                break;

            case R.id.menu_drawer_goFactorsClient:
                ////// ==============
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
                selectedTab(0);
                break;
            case R.id.linearLayout_HomeActivity_itemTabOnlineFactor:
                selectedTab(1);
                break;
            case R.id.linearLayout_HomeActivity_itemTabImageFactor:
                selectedTab(2);
                break;
            case R.id.linearLayout_HomeActivity_itemTabProfile:
                selectedTab(3);
                break;

            case R.id.floatActionButton_homeActivity_btnAddFactor:
                _homePresenter.goToAddNewFactor();
                break;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        _homePresenter.getResultLoginActivity(requestCode , resultCode);
        _homePresenter.getResultInfoFactorActivity(requestCode , resultCode , data);
        _homePresenter.getResultSelectedImageFactor(requestCode , resultCode , data);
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
            selectedTab(0);
        }
        else if (_homePresenter.goToOnlineFactorsFragment()){
            selectedTab(1);
        }
        else if (_homePresenter.goToImageFactorsFragment()){
            selectedTab(2);
        }
        else if (_homePresenter.goToProfileFragment()){
            selectedTab(3);
        }
    }

    private void selectedTab(int itemId){
        _viewPager.setCurrentItem(itemId);
        _homePresenter.showTabSelected(itemId);
    }

    @Override
    public void getDataItemTabFragment(int tabNum, int ColorItemNotSelected, int ColorItemSelected) {
        _imageTabOnlineFactor.setColorFilter(ColorItemNotSelected);
        _imageTabOfflineFactor.setColorFilter(ColorItemNotSelected);
        _imageTabImageFactor.setColorFilter(ColorItemNotSelected);
        _imageTabOProfile.setColorFilter(ColorItemNotSelected);
        _textTabOnlineFactor.setTextColor(ColorItemNotSelected);
        _textTabOfflineFactor.setTextColor(ColorItemNotSelected);
        _textTabOImageFactor.setTextColor(ColorItemNotSelected);
        _textTabProfile.setTextColor(ColorItemNotSelected);

        switch (tabNum){
            case 0:
                _textTabOfflineFactor.setTextColor(ColorItemSelected);
                _imageTabOfflineFactor.setColorFilter(ColorItemSelected);
                break;
            case 1:
                _textTabOnlineFactor.setTextColor(ColorItemSelected);
                _imageTabOnlineFactor.setColorFilter(ColorItemSelected);
                break;
            case 2:
                _textTabOImageFactor.setTextColor(ColorItemSelected);
                _imageTabImageFactor.setColorFilter(ColorItemSelected);
                break;
            case 3:
                _textTabProfile.setTextColor(ColorItemSelected);
                _imageTabOProfile.setColorFilter(ColorItemSelected);
                break;
        }
    }

    @Override
    public void hideFormSelected() {
        _FormListFormSelected.setVisibility(View.GONE);
    }

    @Override
    public void showFormSelected() {
        _FormListFormSelected.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetListFormsSelected(RecyclerViewItemFromSelected recyclerViewItemFromSelected, LinearLayoutManager linearLayoutManager) {
        _listFormSelected.setLayoutManager(linearLayoutManager);
        _listFormSelected.setAdapter(recyclerViewItemFromSelected);
    }


    @Override
    protected void onDestroy() {
        _homePresenter.onDetach();
        super.onDestroy();
    }



}