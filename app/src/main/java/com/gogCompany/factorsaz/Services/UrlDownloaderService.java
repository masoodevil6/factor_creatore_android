package com.gogCompany.factorsaz.Services;


import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Core.ModelAuth;

public class UrlDownloaderService {


    Context _context;
    String _url;
    String _filename;
    ModelAuth _modelAuth;
    public UrlDownloaderService(Context context , String url , String filename, ModelAuth modelAuth){
        this._context = context;
        this._url = url;
        this._filename = filename;
        this._modelAuth = modelAuth;
    }

    public String startDownload(){
        try {
            String titleNotification = " دانلود فایل فاکتور " + _filename;
            DownloadManager downloadManager = (DownloadManager) _context.getSystemService(Context.DOWNLOAD_SERVICE);
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(_url))
                .setMimeType("application/pdf")
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                //.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE)
                .setTitle(titleNotification)
                .addRequestHeader("inputLogin" , _modelAuth.getInputLogin())
                .addRequestHeader("Authorization" , "Bearer " + _modelAuth.getAuthorization())
                .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS ,_filename+".pdf");

            downloadManager.enqueue(request);

            return titleNotification + " کامل شد";
        }
        catch (Exception e){
            Log.d("log", "startDownload: "+e);
        }

        return "";
    }


}
