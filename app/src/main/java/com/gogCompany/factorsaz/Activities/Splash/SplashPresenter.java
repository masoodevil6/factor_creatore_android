package com.gogCompany.factorsaz.Activities.Splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.BroadCast.BroadCastCheckInternet;
import com.gogCompany.factorsaz.R;

import Public.IntentBetweenActivity;
import Public.PopUpWindowMassage;
import Public.Variables;

public class SplashPresenter extends SplashModel
        implements ISplashContract.SplashPresenter {

    ISplashContract.SplashView _view;
    Context _context;
    BroadCastCheckInternet _broadCastCheckInternet;
    PopUpWindowMassage _popUpWindowMassage;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public SplashPresenter(Context context){
        super(context);
        _context = context;
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(ISplashContract.SplashView view) {
        _view = view;

        createAnimationLogo();
        checkLoginClient();
    }


    @Override
    public void createAnimationLogo() {
        Animation animationShowLogo = AnimationUtils.loadAnimation(_context , R.anim.anim_show_logo_left_to_right);

        _view.getAnimationLogo(animationShowLogo);
    }

    private void checkLoginClient() {
        _broadCastCheckInternet = new BroadCastCheckInternet();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        _context.registerReceiver(_broadCastCheckInternet , intentFilter);
        _broadCastCheckInternet.setOnCheckStateInternet(new BroadCastCheckInternet.OnCheckStateInternet() {
            @Override
            public void isConnected() {
                getStateLoginClient(new OnGetStateLoginClient() {
                    @Override
                    public void onCheckedFinish() {
                        gotoHomeActivity();
                    }
                });
            }

            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void isDisconnected() {
                Log.e(Variables.LOG, "isDisconnected: " );
                _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_notConnectedToInternet) , false);
                gotoHomeActivity();
            }
        });
    }

    private void gotoHomeActivity(){
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                IntentBetweenActivity intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
                intentBetweenActivity.goHomeActivity();
            }
        }, 2500);
    }





    @Override
    public void onDetach() {
        _context.unregisterReceiver(_broadCastCheckInternet);
        _view= null;
    }
}
