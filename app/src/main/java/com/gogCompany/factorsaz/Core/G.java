package com.gogCompany.factorsaz.Core;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;

import com.gogCompany.factorsaz.Services.CreateLogCrashApp;

public class G extends Application {

    public static String ClientEmail = "";
    public static boolean refreshNewFactor = false;

    @Override
    public void onCreate() {
        super.onCreate();
        Thread.setDefaultUncaughtExceptionHandler(new CreateLogCrashApp(getApplicationContext()));
    }



}
