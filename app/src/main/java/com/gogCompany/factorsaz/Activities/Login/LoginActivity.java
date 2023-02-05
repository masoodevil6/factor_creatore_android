package com.gogCompany.factorsaz.Activities.Login;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.os.Bundle;
import android.widget.FrameLayout;

import com.gogCompany.factorsaz.Activities.Splash.ISplashContract;
import com.gogCompany.factorsaz.Activities.Splash.SplashActivity;
import com.gogCompany.factorsaz.Activities.Splash.SplashPresenter;
import com.gogCompany.factorsaz.R;

public class LoginActivity extends AppCompatActivity implements ILoginContract.LoginView{

    private ILoginContract.LoginPresenter _loginPresenter;
    FragmentManager _fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        castViews();
        preparationMVP();
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _loginPresenter = new LoginPresenter(LoginActivity.this , this ,getSupportFragmentManager() , R.id.frameLayout_loginActivity_formFragment);
        _loginPresenter.onAttach(this);
    }


    @Override
    protected void onDestroy() {
        _loginPresenter.onDetach();
        super.onDestroy();
    }
}