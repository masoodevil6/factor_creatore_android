package com.gogCompany.factorsaz.Activities.Home;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

import com.gogCompany.factorsaz.R;
import com.google.android.material.navigation.NavigationView;

public class HomeActivity extends AppCompatActivity
        implements IHomeContract.HomeView , NavigationView.OnNavigationItemSelectedListener {

    private IHomeContract.HomePresenter _homePresenter;
    private DrawerLayout _drawerLayout;
    private Toolbar _toolbar;
    private NavigationView _navigationView;

    Menu _menu;
    Menu _menuNav;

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
    }

    private void actionPage() {
        _navigationView.setNavigationItemSelectedListener(this);
    }

    private void preparationMVP() {
        _homePresenter = new HomePresenter(HomeActivity.this);
        _homePresenter.onAttach(this);
    }

    private void preparationTooBar() {
        _toolbar.setTitle("");
        setSupportActionBar(_toolbar);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (_menu != null){
            ReadyItemsHeaderMenu();
        }
        if (_menuNav != null){
            ReadyItemsDrawerMenu();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar_home , menu);
        _menu = menu;
        ReadyItemsHeaderMenu();
        return true;
    }

    private void ReadyItemsHeaderMenu(){
        if (ClientEmail.equals("")){
            _menu.findItem(R.id.menu_toolbar_login).setVisible(true);
            _menu.findItem(R.id.menu_toolbar_panel).setVisible(false);
        }
        else {
            _menu.findItem(R.id.menu_toolbar_login).setVisible(false);
            _menu.findItem(R.id.menu_toolbar_panel).setVisible(true);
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
                ////// ==============
                break;

            case R.id.menu_drawer_createFactor:
                ////// ==============
                break;

            case R.id.menu_drawer_aboutUs:
                ////// ==============
                break;

            case R.id.menu_drawer_site:
                _homePresenter.gotToSite();
                break;

            case R.id.menu_drawer_goToAddUnit:
                ////// ==============
                break;

            case R.id.menu_drawer_goToAddStores:
                ////// ==============
                break;

            case R.id.menu_drawer_goToListForms:
                ////// ==============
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


    @Override
    public void readyItemMainMenu() {
        ReadyItemsHeaderMenu();
    }
    @Override
    public void readyItemDrawerMenus() {
        ReadyItemsDrawerMenu();
    }





    @Override
    protected void onDestroy() {
        _homePresenter.onDetach();
        super.onDestroy();
    }



}