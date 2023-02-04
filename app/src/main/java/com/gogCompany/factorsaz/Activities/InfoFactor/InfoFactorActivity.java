package com.gogCompany.factorsaz.Activities.InfoFactor;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.gogCompany.factorsaz.Activities.Splash.SplashActivity;
import com.gogCompany.factorsaz.Activities.Splash.SplashPresenter;
import com.gogCompany.factorsaz.R;

public class InfoFactorActivity extends AppCompatActivity implements IInfoFactorContract.InfoFactorView{

    IInfoFactorContract.InfoFactorPresenter _infoFactorPresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_factor);

        castViews();
        preparationMVP();
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _infoFactorPresenter = new InfoFactorPresenter(InfoFactorActivity.this);
        _infoFactorPresenter.onAttach(this);
    }

    @Override
    protected void onDestroy() {
        _infoFactorPresenter.onDetach();
        super.onDestroy();
    }
}