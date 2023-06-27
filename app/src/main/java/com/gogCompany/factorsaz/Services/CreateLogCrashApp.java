package com.gogCompany.factorsaz.Services;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;

import com.gogCompany.factorsaz.BuildConfig;

import java.io.BufferedReader;
import java.io.Console;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

import Public.Helpers;
import Retrofit.APIs.IApiPublicRequest;
import Retrofit.Context.NetworkContext;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateLogCrashApp implements Thread.UncaughtExceptionHandler {

    public static final String  SHEARED_REPORT_CRASH = "crash_app_reporter";
    public static final String  File_REPORT_CRASH = "stack.trace";
    private StringBuilder _report;


    Context _context;
    private Thread.UncaughtExceptionHandler defaultUEH;

    public CreateLogCrashApp(Context context) {
        this.defaultUEH = Thread.getDefaultUncaughtExceptionHandler();
        _context = context;

        _report = new StringBuilder("");
    }

    @Override
    public void uncaughtException(@NonNull Thread t, @NonNull Throwable e) {
        reportStackTrace(e);
        reportCause(e);
        saveReportCrashApp();

        defaultUEH.uncaughtException(t, e);
    }

    private void reportStackTrace(Throwable e){
        StackTraceElement[] arr = e.getStackTrace();

        _report.append("-------- Stack trace ------<br/>");
        _report.append(e.toString()).append("<br/><br/>");

        for (StackTraceElement stackTraceElement : arr) {
            _report.append("    ").append(stackTraceElement.toString()).append("<br/>");
        }
        _report.append("--------------------------<br/>");
    }

    private void reportCause(Throwable e){
        Throwable cause = e.getCause();
        if(cause != null) {
            _report.append("--------- Cause ---------<br/><br/>");
            _report.append(cause.toString()).append("<br/>");
            StackTraceElement[] arr = cause.getStackTrace();
            for (StackTraceElement stackTraceElement : arr) {
                _report.append("    ").append(stackTraceElement.toString()).append("<br/>");
            }
            _report.append("-------------------------<br/><br/>");
        }
    }

    private void saveReportCrashApp(){

        try {
            FileOutputStream trace = _context.openFileOutput(File_REPORT_CRASH, Context.MODE_PRIVATE);
            trace.write(_report.toString().getBytes());
            trace.close();
        } catch(IOException ioe) {
            Log.d("log", "saveReportCrashApp: "+ioe);
        }
    }


}
