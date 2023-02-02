package com.gogCompany.factorsaz.BroadCast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class BroadCastCheckInternet extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (checkNetwork(context)) {
            onCheckStateInternet.isConnected();
        } else {
            onCheckStateInternet.isDisconnected();
        }
    }

    private boolean checkNetwork(Context mContext) {
        try {
            ConnectivityManager conManager = (ConnectivityManager) mContext.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo nInfo = conManager.getActiveNetworkInfo();
            return (nInfo != null && nInfo.isConnected());
        } catch (NullPointerException e) {
            e.printStackTrace();
            return false;
        }
    }

    OnCheckStateInternet onCheckStateInternet;
    public void setOnCheckStateInternet(OnCheckStateInternet onCheckStateInternet){
        this.onCheckStateInternet = onCheckStateInternet;
    }

    public interface OnCheckStateInternet {
        void isConnected();
        void isDisconnected();
    }
}
