package com.gogCompany.factorsaz.BroadCast;

import static android.content.Context.DOWNLOAD_SERVICE;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import com.gogCompany.factorsaz.BuildConfig;
import com.gogCompany.factorsaz.Services.DownloadService;
import com.google.android.material.snackbar.Snackbar;

import java.io.File;

import Public.Helpers;

public class BroadCastCompleteDownload extends BroadcastReceiver
{

    OnCompleteDownload _onCompleteDownload;

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() == "android.intent.action.DOWNLOAD_COMPLETE"){


            Bundle extras = intent.getExtras();
            if (extras != null){
                if (extras.containsKey(DownloadService.IntentUriPath)){
                    String uriString = intent.getStringExtra(DownloadService.IntentUriPath);
                    Uri uri = Uri.parse(uriString);

                    String fileName = "";
                    if (extras.containsKey(DownloadService.IntentFileName)){
                        fileName = intent.getStringExtra(DownloadService.IntentFileName);
                    }

                    if (_onCompleteDownload!=null){
                        _onCompleteDownload.onFinishDownload(uri , fileName);
                    }
                }
                else if (extras.containsKey(DownloadManager.EXTRA_DOWNLOAD_ID)){
                    long id = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1L);
                    if (id != -1L) {
                        DownloadManager manager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
                        Uri uri = manager.getUriForDownloadedFile(id);
                        if (uri != null){
                            if (_onCompleteDownload!=null){
                                _onCompleteDownload.onFinishDownload(uri , "");
                            }
                            //openDownloadFile(context , uri);
                        }
                    }
                }
            }

        }
    }

    private void openDownloadFile(Context context, Uri fileUri) {
        Intent pdfOpenIntent = new Intent(Intent.ACTION_VIEW);
        pdfOpenIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        pdfOpenIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        pdfOpenIntent.setClipData(ClipData.newRawUri("", fileUri));
        pdfOpenIntent.setDataAndType(fileUri, "application/pdf");
        pdfOpenIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION |  Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
        try {
            context.startActivity(pdfOpenIntent);
        } catch (ActivityNotFoundException activityNotFoundException) {
            Toast.makeText(context,"فایل یافت نشد",Toast.LENGTH_LONG).show();
        }
    }


    public void setOnCompleteDownload(OnCompleteDownload onCompleteDownload){
        this._onCompleteDownload = onCompleteDownload;
    }

    public interface OnCompleteDownload{
        void onFinishDownload(Uri uri , String fileName);
    }
}
