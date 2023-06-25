package com.gogCompany.factorsaz.Activities.Export.Fragments.Complete;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.View;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;

import com.gogCompany.factorsaz.BroadCast.BroadCastCompleteDownload;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.RequestRunTimePermission;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.Services.UrlDownloaderService;
import com.google.android.material.snackbar.Snackbar;

import Public.Variables;

public class CompleteFactorPresenter extends CompleteFactorModel implements ICompleteFactorContract.CompleteFactorPresenter {

    IntentBetweenActivity _intentBetweenActivity;
    RequestRunTimePermission _requestRunTimePermission;
    BroadCastCompleteDownload _broadCastCompleteDownload;

    Context _context;
    Activity _activity;
    View _viewBase;
    String _resNum;
    public CompleteFactorPresenter(Context context, Activity activity , View viewBase , String resNum) {
        super(context);
        _context = context;
        _activity = activity;
        _viewBase = viewBase;
        _resNum = resNum;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _requestRunTimePermission = new RequestRunTimePermission(
                Variables.PERMISSION_STORAGE ,
                Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_FACTOR_FRAGMENT,
                context ,
                activity ,
                context.getString(R.string.Messages_titleGetPermissionStorage)
        );
    }

    @Override
    public void onAttach(ICompleteFactorContract.CompleteFactorView view) {
        _view = view;

        _broadCastCompleteDownload = new BroadCastCompleteDownload();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
        _context.registerReceiver(_broadCastCompleteDownload , intentFilter);
    }

    @Override
    public void onRequestDownloadFactorCreated() {
        if (_view != null){
            onCheckExistPermissionStorage();
        }
    }

    public void onCheckExistPermissionStorage() {
        if (_view != null){
            if (_requestRunTimePermission.checkRequestExist()){
                doDownloadFactorFromResNum();
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (_view != null){
            if (_requestRunTimePermission.onRequestPermissionsResult(requestCode , permissions , grantResults )){
                doDownloadFactorFromResNum();
            }
        }
    }

    private void doDownloadFactorFromResNum(){
        if (_view != null){
            /*ModelAuth modelAuth = getModelHeaderLogin();
            String url = Variables.WebDownloadFactor + _resNum;
            UrlDownloaderService urlDownloaderService = new UrlDownloaderService(_context , url , _resNum , modelAuth);
            String textComplete = urlDownloaderService.startDownload();*/

            _intentBetweenActivity.startServiceDownloadFactor(_resNum);

            _broadCastCompleteDownload.setOnCompleteDownload(new BroadCastCompleteDownload.OnCompleteDownload() {
                @Override
                public void onFinishDownload(Uri uri , String fileName) {
                    String titleNotification = " دانلود فایل فاکتور " + fileName + " کامل شد";
                    Snackbar snackbar = Snackbar.make(_viewBase , titleNotification , Snackbar.LENGTH_LONG)
                            .setAction("باز کردن", new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    _intentBetweenActivity.openFilePdfFactor(uri);
                                }
                            })
                            .setBackgroundTint(ContextCompat.getColor(_context, R.color.grey_700))
                            .setTextColor(ContextCompat.getColor(_context, R.color.white))
                            .setActionTextColor(ContextCompat.getColor(_context, R.color.lightBlue_400));
                    snackbar.show();
                }
            });

        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _context.unregisterReceiver(_broadCastCompleteDownload);
            _view = null;
        }
    }


}
