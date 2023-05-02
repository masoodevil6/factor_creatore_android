package com.gogCompany.factorsaz.Core;

import android.content.Context;
import android.content.SharedPreferences;

import java.sql.Timestamp;

import static com.gogCompany.factorsaz.Core.G.ClientEmail;

public class BaseModel {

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

    private SharedPreferences getSharedPreferencesLogin(){
        return context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
    }

    private SharedPreferences getSharedPreferencesSetting(){
        return context.getSharedPreferences("Setting" , Context.MODE_PRIVATE);
    }

}
