package com.gogCompany.factorsaz.Activities.Splash;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Publics.Views.LoadingCustom;
import com.gogCompany.factorsaz.R;


public class SplashActivity extends AppCompatActivity implements ISplashContract.SplashView {

    private SplashPresenter _splashPresenter;

    ImageView _logo;
    View _loadingInternet;
    LinearLayout _provideByCompany;
    LoadingCustom _loadingCustom;
    TextView _appName;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        castViews();
        preparationMVP();
    }

    private void castViews() {
        _logo = (ImageView) findViewById(R.id.imageView_splashActivity_logo);
        _appName = (TextView) findViewById(R.id.textView_splashActivity_appName);
        _provideByCompany = (LinearLayout) findViewById(R.id.SplashActivity_ProvideByCompany);
        _loadingInternet = (View) findViewById(R.id.progress_introActivity_loadingInternet);
        _loadingCustom = new LoadingCustom(SplashActivity.this , _loadingInternet);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _splashPresenter = new SplashPresenter(SplashActivity.this , this);
        _splashPresenter.onAttach(this);
    }

    @Override
    public void getAnimationLogo(Animation animation) {
        _logo.setAnimation(animation);
        //_provideByCompany.setAnimation(animation);
        _appName.setAnimation(animation);
        animation.start();
        _loadingCustom.showLoadingLayout();
    }

    @Override
    protected void onDestroy() {
        _splashPresenter.onDetach();
        super.onDestroy();
    }
}