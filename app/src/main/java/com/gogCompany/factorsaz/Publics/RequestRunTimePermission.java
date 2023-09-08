package com.gogCompany.factorsaz.Publics;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import Public.Variables;

public class RequestRunTimePermission {

    private String[] _permissions;
    private int _codePermission;
    private Context _context;
    private Activity _activity;
    private String _msgPermission;

    public RequestRunTimePermission(String[] permissions , int codePermission, Context context, Activity activity , String msgPermission){
        _permissions = permissions;
        _codePermission = codePermission;
        _context = context;
        _activity = activity;
        _msgPermission = msgPermission;
    }

    public boolean checkRequestExist(){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
            for (String permission : _permissions) {
                int checkPermission = ContextCompat.checkSelfPermission( _context , permission);
                if (checkPermission == PackageManager.PERMISSION_GRANTED){
                    return true;
                }
                else{
                    requestPermissionStorage();
                    return false;
                }
            }
        }
        else {
            return true;
        }
        return false;
    }

    private void requestPermissionStorage() {

        if (ActivityCompat.shouldShowRequestPermissionRationale(_activity , _permissions[0])){

            new AlertDialog.Builder(_context)
                    .setTitle("مجوز های مورد نیاز")
                    .setMessage(_msgPermission)
                    .setPositiveButton("تایید", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            showRequest();
                        }
                    })
                    .setNegativeButton("لغو", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    })
                    .create()
                    .show();

        }
        else {
            showRequest();
        }
    }

    public boolean onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
       if (requestCode == _codePermission  ){
           if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
             return  true;
           }
           else{
               Toast.makeText(_context , "نیاز به تایید مجوز 'فایل ها و رسانه ها' برای فاکتور ساز " , Toast.LENGTH_SHORT).show();
               Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
               Uri uri = Uri.fromParts("package", _context.getPackageName(), null);
               intent.setData(uri);
               _context.startActivity(intent);
           }
       }
        return  false;
    }


    private void showRequest(){
        ActivityCompat.requestPermissions(_activity, _permissions , _codePermission);
    }
}
