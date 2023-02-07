package com.gogCompany.factorsaz.Publics;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;

import com.gogCompany.factorsaz.Activities.Home.HomeActivity;
import com.gogCompany.factorsaz.Activities.InfoFactor.InfoFactorActivity;
import com.gogCompany.factorsaz.Activities.Login.LoginActivity;
import com.gogCompany.factorsaz.Activities.Product.ProductActivity;
import com.gogCompany.factorsaz.Activities.Store.Info.InfoStoreActivity;
import com.gogCompany.factorsaz.Activities.Store.List.ListStoreActivity;
import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitActivity;
import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitModel;
import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitActivity;

import java.util.ArrayList;

import Public.Variables;
import Room.Models.FactorProductModel;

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
        finishActivity();
    }




    public void goToLoginActivityForResult(Activity activity){
        Intent intent = new Intent(context , LoginActivity.class);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_LOGIN_ACTIVITY);
    }
    public void goBackHomeFromLoginActivityForResult(Activity activity){
        Intent intent = new Intent(context , HomeActivity.class);
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();
    }




    public void goToAddFactorActivityForResult(long factorId, Activity activity){
        Intent intent = new Intent(context , InfoFactorActivity.class);
        intent.putExtra("factorId" , factorId);
        goToActivityForResult(intent ,activity , Variables.REQUEST_CODE_ADD_FACTOR_ACTIVITY);
    }
    public void goBackHomeFromInfoFactorActivityForResult(long factorId , Activity activity){
        Intent intent = new Intent(context , HomeActivity.class);
        intent.putExtra("factorId" , factorId);
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();
    }



    public void goToListUnitsActivity(){
        Intent intent = new Intent(context , ListUnitActivity.class);
        goToActivity(intent);
    }
    public void goToInfoUnitActivityForResult(long unitId , Activity activity){
        Intent intent = new Intent(context , InfoUnitActivity.class);
        intent.putExtra("unitId" , unitId);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_ADD_UNIT_ACTIVITY);
    }
    public void goBackListUnitsFromInfoActivityForResult(Activity activity , boolean withError){
        Intent intent = new Intent(context , ListUnitActivity.class);
        if (withError){
            activity.setResult(Activity.RESULT_CANCELED , intent);
        }
        else {
            activity.setResult(Activity.RESULT_OK , intent);
        }
        activity.finish();
    }




    public void goToListStoresActivity(){
        Intent intent = new Intent(context , ListStoreActivity.class);
        goToActivity(intent);
    }
    public void goToInfoStoreActivityForResult(long storeId , Activity activity){
        Intent intent = new Intent(context , InfoStoreActivity.class);
        intent.putExtra("storeId" , storeId);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_ADD_STORE_ACTIVITY);
    }
    public void goBackListStoreFromInfoActivityForResult(Activity activity , boolean withError){
        Intent intent = new Intent(context , ListStoreActivity.class);
        if (withError){
            activity.setResult(Activity.RESULT_CANCELED , intent);
        }
        else {
            activity.setResult(Activity.RESULT_OK , intent);
        }
        activity.finish();
    }





    public void goToProductActivityForResult(FactorProductModel productModel , long productKey , Activity activity ){
        Intent intent = new Intent(context , ProductActivity.class);
        intent.putExtra("productModel" ,  productModel);
        intent.putExtra("productKey" , productKey);
        goToActivityForResult(intent , activity , Variables.REQUEST_CODE_ADD_PRODUCT_ACTIVITY);
    }
    public void goBackInfoFactorFromProductActivityForResultSuccess(FactorProductModel productModel , long productKey ,Activity activity){
        Intent intent = new Intent(context , ListUnitActivity.class);
        intent.putExtra("productModel" ,  productModel);
        intent.putExtra("productKey" , productKey);
        activity.setResult(Activity.RESULT_OK , intent);
        activity.finish();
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



    ///// ====================================================================
    private void goToActivity(Intent intent){
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }

    private void goToActivityForResult(Intent intent , Activity activity , int requestCode){
        activity.startActivityForResult(intent , requestCode);
    }

    private void finishActivity(){
        ((Activity) context).finish();
    }

}
