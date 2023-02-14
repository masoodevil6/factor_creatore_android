package com.gogCompany.factorsaz.Publics;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.cardview.widget.CardView;

import com.gogCompany.factorsaz.BroadCast.BroadCastCheckInternet;
import com.gogCompany.factorsaz.Publics.Views.LoadingCustom;
import com.gogCompany.factorsaz.R;

public class LoadingDataLayout {


    View view;
    OnFinishCheckNetLoadingData onFinishCheckNetLoadingData;
    LinearLayout errorLoading;
    FrameLayout loadingData;
    CardView btnCheck;

    Boolean showProgress;
    Context context;

    LoadingCustom loadingCustom;

    public LoadingDataLayout(Context context , View view){
        this.context = context;
        this.view = view;
        showProgress = true;
        preparationLayout();
    }

    public LoadingDataLayout(Context context , View view , Boolean showProgress){
        this.context = context;
        this.view = view;
        this.showProgress = showProgress;
        preparationLayout();
    }

    private void preparationLayout(){

        loadingCustom = new LoadingCustom(context , view);

        loadingData = (FrameLayout) view.findViewById(R.id.LinearLayout_layoutLoadingData_loadingData);

        errorLoading = (LinearLayout) view.findViewById(R.id.LinearLayout_layoutLoadingData_errorLoading);
        btnCheck = (CardView) view.findViewById(R.id.cardView_layoutLoadingData_btnCheck);

    }


    public void startLoadingData(OnFinishCheckNetLoadingData onFinishCheckNetLoadingData){
        this.onFinishCheckNetLoadingData = onFinishCheckNetLoadingData;
        repeatProgress(true);
    }

    public void finishLoadingData(){
        view.setVisibility(View.GONE);
        hideAllLayout();
    }

    private void showLoadingLayout(){
        hideAllLayout();
        view.setVisibility(View.VISIBLE);
        loadingData.setVisibility(View.VISIBLE);

        loadingCustom.showLoadingLayout();

    }

    public void showErrorLayout(){
        hideAllLayout();
        view.setVisibility(View.VISIBLE);
        errorLoading.setVisibility(View.VISIBLE);
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                repeatProgress(false);
            }
        });
    }

    public void hideAllLayout(){
        loadingData.setVisibility(View.GONE);
        errorLoading.setVisibility(View.GONE);

        loadingCustom.cancelAnimationLoading();
    }

    private void repeatProgress(Boolean progerss){
        if (showProgress && progerss){
            showLoadingLayout();
        }
        checkExistInternet(!progerss);
    }

    private void checkExistInternet(Boolean progerss) {
        BroadCastCheckInternet broadCastCheckInternet = new BroadCastCheckInternet();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(broadCastCheckInternet , intentFilter);
        broadCastCheckInternet.setOnCheckStateInternet(new BroadCastCheckInternet.OnCheckStateInternet() {
            @Override
            public void isConnected() {
                context.unregisterReceiver(broadCastCheckInternet);

                Handler handler = new Handler();
                Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        if (!showProgress){
                            finishLoadingData();
                        }
                        if (progerss && showProgress){
                            showLoadingLayout();
                        }
                        onFinishCheckNetLoadingData.onFinish();
                    }
                };
                handler.postDelayed(runnable, 500);

            }

            @Override
            public void isDisconnected() {
                context.unregisterReceiver(broadCastCheckInternet);
                showErrorLayout();
            }
        });
    }

    public interface OnFinishCheckNetLoadingData {
        void onFinish();
    }
}
