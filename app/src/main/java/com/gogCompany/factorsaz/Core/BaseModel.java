package com.gogCompany.factorsaz.Core;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

import com.gogCompany.factorsaz.Services.CreateLogCrashApp;

import Room.Context.LocalContext;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Models.ProductUnitModel;

public class BaseModel {


    String[] _unitsDefault = new String[]{
            "عدد" , "گرم" , "کیلوگرم", "تن" , "جین" , "متر" , "متر مربع" , "متر مکعب" , "سانتی متر" , "جعبه" , "باکس" , "کارتن"
    };


    Context context;
    public BaseModel(Context context){
        this.context = context;
    }

    protected String[] getDataLastLogin(){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        String email = sharedPreferences.getString("inputLogin" , "");
        String token = sharedPreferences.getString("clientToken" , "");
        return new String[]{email, token};
    }

    public void setupDataLogin(String clientEmail , String clientToken){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("inputLogin" , clientEmail)
                .putString("clientToken" , clientToken)
                .apply();
        G.refreshNewFactor = true;
        ClientEmail = clientEmail;
    }

    protected void exitFromPanelClient(){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("inputLogin" , "")
                .putString("clientToken" , "")
                .apply();
        ClientEmail = "";
    }


    protected void setClientEmailConnected(){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        ClientEmail = sharedPreferences.getString("inputLogin" , "");
    }

    protected String getClientEmailConnected(){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        return sharedPreferences.getString("inputLogin" , "");
    }

    protected boolean checkLoginClient(){
        if (!ClientEmail.equals("")){
            return  true;
        }
        return  false;
    }



    /*protected ModelAuth getModelHeaderLogin(){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        ModelAuth modelAuth = new ModelAuth(context);
        modelAuth.setInputLogin(sharedPreferences.getString("inputLogin" , ""));
        modelAuth.setAuthorization(sharedPreferences.getString("clientToken" , ""));
        return modelAuth;
    }*/




    ////// ================================================================

    protected String getLogoNameSaved(){
        SharedPreferences sharedPreferences = getSharedPreferencesSetting();
        return sharedPreferences.getString("logoName" , "");
    }

    protected void setNewLogoFileName(String logoName){
        SharedPreferences sharedPreferences = getSharedPreferencesSetting();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("logoName" , logoName)
                .apply();
    }

    protected boolean setDeleteLogoFileName(){
        String logoFileName = getLogoNameSaved();
        if (logoFileName != null && !logoFileName.equals("")){
            SharedPreferences sharedPreferences = getSharedPreferencesSetting();
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("logoName" , "").apply();
            return  true;
        }
        return  false;
    }





    protected String getMohrNameSaved(){
        SharedPreferences sharedPreferences = getSharedPreferencesSetting();
        return sharedPreferences.getString("MohrName" , "");
    }

    protected void setNewMohrFileName(String mohrName){
        SharedPreferences sharedPreferences = getSharedPreferencesSetting();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("MohrName" , mohrName)
                .apply();
    }

    protected boolean setDeleteMohrFileName(){
        String MohrFileName = getMohrNameSaved();
        if (MohrFileName != null && !MohrFileName.equals("")){
            SharedPreferences sharedPreferences = getSharedPreferencesSetting();
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("MohrName" , "").apply();
            return  true;
        }
        return  false;
    }




    ////// ================================================================



    protected String getCookieBasket(){
        SharedPreferences sharedPreferences = getSharedPreferencesSetting();
        if (sharedPreferences.contains("cookieBasket")){
            return sharedPreferences.getString("cookieBasket" , "");
        }
        else {
            Long tsLong = System.currentTimeMillis()/1000;
            String ts = tsLong.toString();

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("cookieBasket" , ts)
                    .apply();
            return ts;
        }
    }





    ////// ================================================================

    protected void checkInsertDefaultUnit(){
        SharedPreferences sharedPreferences = getSharedPreferencesSetting();

        boolean inserted = false;
        if (sharedPreferences.contains("defaultUnitInserted")){
            inserted = sharedPreferences.getBoolean("defaultUnitInserted" , false);
        }

        if (!inserted){
            IProductUnitRepository _productUnitRepository = LocalContext.productUnitRepository(context);

            List<ProductUnitModel> listProductUnit = _productUnitRepository.GetAllResult();

            for (String itemUnitDefault: _unitsDefault) {
                boolean existInListInserted = false;
                for (ProductUnitModel itemUnit: listProductUnit) {
                    if (itemUnitDefault.trim().equals(itemUnit.getProductUnitTitle())){
                        existInListInserted = true;
                    }
                }

                if (!existInListInserted){
                    ProductUnitModel productUnitModel = new ProductUnitModel();
                    productUnitModel.setProductUnitTitle(itemUnitDefault);
                    _productUnitRepository.InsertResult(productUnitModel);
                }
            }

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("defaultUnitInserted" , true).apply();
        }
    }




    protected String getLastReportCrash(){
        try {
            InputStream file =context.openFileInput(CreateLogCrashApp.File_REPORT_CRASH);
            BufferedReader reader = new BufferedReader(new InputStreamReader(file));
            return reader.readLine();
        }
        catch(IOException ioe) {
            return "";
        }

    }

    protected void removeLastReportCrash(){
        try {
            File file = context.getFileStreamPath(CreateLogCrashApp.File_REPORT_CRASH);
            boolean res = file.delete();
        }
        catch(Exception e) {
            Log.d("log", "removeLastReportCrash: " + e);
        }

    }


    ////// ================================================================

    private SharedPreferences getSharedPreferencesLogin(){
        return context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
    }

    private SharedPreferences getSharedPreferencesSetting(){
        return context.getSharedPreferences("Setting" , Context.MODE_PRIVATE);
    }





}
