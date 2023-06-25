package com.gogCompany.factorsaz.Core;

import android.content.Context;
import android.content.SharedPreferences;

public class ModelAuth {
    private String inputLogin;
    private String authorization;

    public ModelAuth(Context context){
        SharedPreferences sharedPreferences = context.getSharedPreferences("userDataLogin" , Context.MODE_PRIVATE);
        String email = sharedPreferences.getString("inputLogin" , "");
        String token = sharedPreferences.getString("clientToken" , "");

        setAuthorization(token);
        setInputLogin(email);
    }


    public String getInputLogin() {
        return inputLogin;
    }

    public void setInputLogin(String inputLogin) {
        this.inputLogin = inputLogin;
    }

    public String getAuthorization() {
        return authorization;
    }

    public void setAuthorization(String authorization) {
        this.authorization = authorization;
    }
}
