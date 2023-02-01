package com.gogCompany.factorsaz.Activities.Splash;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.gogCompany.factorsaz.R;

public class SplashActivity extends AppCompatActivity implements ISplashContract.SplashView {

    private SplashPresenter _splashPresenter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        castViews();
        preparationMVP();
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _splashPresenter = new SplashPresenter(SplashActivity.this);
        _splashPresenter.onAttach(this);
    }
}