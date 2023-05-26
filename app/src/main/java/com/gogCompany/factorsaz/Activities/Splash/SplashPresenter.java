package com.gogCompany.factorsaz.Activities.Splash;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.BroadCast.BroadCastCheckInternet;
import com.gogCompany.factorsaz.R;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;

public class SplashPresenter extends SplashModel implements ISplashContract.SplashPresenter {

    Context _context;
    Activity _activity;
    BroadCastCheckInternet _broadCastCheckInternet;
    PopUpWindowMassage _popUpWindowMassage;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public SplashPresenter(Context context , Activity activity){
        super(context);
        _context = context;
        _activity = activity;
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(ISplashContract.SplashView view) {
        _view = view;

        createAnimationLogo();
        checkStatusLoginClient();
    }


    @Override
    public void createAnimationLogo() {
        Animation animationShowLogo = AnimationUtils.loadAnimation(_context , R.anim.anim_show_logo_left_to_right);

        _view.getAnimationLogo(animationShowLogo);
    }

    private void checkStatusLoginClient() {
        if (_view != null){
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
                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_notConnectedToInternet) , false);
                    gotoHomeActivity();
                }
            });
        }
    }

    private void gotoHomeActivity(){
        if (_view != null){
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    IntentBetweenActivity intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
                    intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
                }
            }, 2500);
        }

    }





    @Override
    public void onDetach() {
        if (_view != null){
            _context.unregisterReceiver(_broadCastCheckInternet);
            _view= null;
        }
    }
}
