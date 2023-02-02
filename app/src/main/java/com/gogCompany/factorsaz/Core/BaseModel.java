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
        String email = sharedPreferences.getString("clientEmail" , "");
        String token = sharedPreferences.getString("clientToken" , "");
        return new String[]{email, token};
    }

    public void setupDataLogin(String clientEmail , String clientToken){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("clientEmail" , clientEmail)
                .putString("clientToken" , clientToken)
                .apply();
        ClientEmail = clientEmail;
    }

    protected void existFromPanelClient(){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("clientEmail" , "")
                .putString("clientToken" , "")
                .apply();
        ClientEmail = "";
    }


    protected void setClientEmailConnected(){
        SharedPreferences sharedPreferences = getSharedPreferencesLogin();
        ClientEmail = sharedPreferences.getString("clientEmail" , "");
    }


    ////// ================================================================

    private SharedPreferences getSharedPreferencesLogin(){
        return context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
    }

}
