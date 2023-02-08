package com.gogCompany.factorsaz.Core;

import android.content.Context;
import android.content.SharedPreferences;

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

    protected boolean checkLoginClient(){
        if (!ClientEmail.equals("")){
            return  true;
        }
        return  false;
    }


    ////// ================================================================

    private SharedPreferences getSharedPreferencesLogin(){
        return context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
    }

}
