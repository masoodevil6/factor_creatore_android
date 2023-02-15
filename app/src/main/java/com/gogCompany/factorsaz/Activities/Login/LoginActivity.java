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

    String _textErrorMsg = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        getIntents();
        castViews();
        preparationMVP();
    }

    private void getIntents() {
        Bundle extras = getIntent().getExtras();
        if (extras != null){
            if (extras.containsKey("errorMsg")){
                _textErrorMsg = extras.getString("errorMsg" , "");
            }
        }
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _loginPresenter = new LoginPresenter(LoginActivity.this , this ,getSupportFragmentManager() , _textErrorMsg);
        _loginPresenter.onAttach(this);
    }


    @Override
    protected void onDestroy() {
        _loginPresenter.onDetach();
        super.onDestroy();
    }
}