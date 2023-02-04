package com.gogCompany.factorsaz.Publics;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import com.gogCompany.factorsaz.Activities.Home.HomeActivity;
import com.gogCompany.factorsaz.Activities.InfoFactor.InfoFactorActivity;
import com.gogCompany.factorsaz.Activities.Login.LoginActivity;
import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitActivity;

public class IntentBetweenActivity {

    private static IntentBetweenActivity intentBetweenActivity;
    Context context;
    private IntentBetweenActivity(Context context){
        this.context = context;
    }

    public static IntentBetweenActivity getInstance(Context context){
        if (intentBetweenActivity == null){
            intentBetweenActivity = new IntentBetweenActivity(context);
        }
        return intentBetweenActivity;
    }


    public void goToHomeActivityWithFinishActivity(){
        Intent intent = new Intent(context , HomeActivity.class);
        goToActivity(intent);
        ((Activity) context).finish();
    }

    public void goToLoginActivity(){
        Intent intent = new Intent(context , LoginActivity.class);
        goToActivity(intent);
    }

    public void goToAddFactorActivity(){
        Intent intent = new Intent(context , InfoFactorActivity.class);
        goToActivity(intent);
    }

    public void goToListUnitsActivity(){
        Intent intent = new Intent(context , ListUnitActivity.class);
        goToActivity(intent);
    }



    public void goToUrl(String url){
        Uri uri = Uri.parse(url); // missing 'http://' will cause crashed
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        goToActivity(intent);
    }

    public void resetActivity(Activity activity){
        Intent intent=new Intent();
        intent.setClass(context, activity.getClass());
        activity.finish();
        goToActivity(intent);
    }


    private void goToActivity(Intent intent){
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }


}
