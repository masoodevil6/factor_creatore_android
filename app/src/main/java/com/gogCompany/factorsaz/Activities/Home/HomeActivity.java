package com.gogCompany.factorsaz.Activities.Home;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import com.gogCompany.factorsaz.Activities.Splash.SplashActivity;
import com.gogCompany.factorsaz.Activities.Splash.SplashPresenter;
import com.gogCompany.factorsaz.R;

public class HomeActivity extends AppCompatActivity implements IHomeContract.HomeView {


    private HomePresenter _homePresenter;
    DrawerLayout _drawerLayout;
    Toolbar _toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        castViews();
        preparationDrawerLayout();

        preparationMVP();
        preparationTooBar();
    }

    private void castViews() {
        _drawerLayout =(DrawerLayout) findViewById(R.id.drawerLayout_homeActivity);
        _toolbar = (Toolbar) findViewById(R.id.toolbar_homeActivity);
    }

    private void preparationMVP() {
        _homePresenter = new HomePresenter(HomeActivity.this);
        _homePresenter.onAttach(this);
    }



    private void preparationTooBar() {
        setSupportActionBar(_toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar_home , menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getGroupId();
        switch (id){
            case R.id.menu_toolbar_login:

                break;
        }
        return  true;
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









    @Override
    protected void onDestroy() {
        _homePresenter.onDetach();
        super.onDestroy();
    }
}