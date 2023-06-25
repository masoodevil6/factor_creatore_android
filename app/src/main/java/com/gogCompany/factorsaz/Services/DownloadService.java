package com.gogCompany.factorsaz.Services;

import android.app.DownloadManager;
import android.app.IntentService;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.app.TaskStackBuilder;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.gogCompany.factorsaz.Activities.Home.HomeActivity;
import com.gogCompany.factorsaz.BuildConfig;
import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Core.ModelAuth;
import com.gogCompany.factorsaz.R;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import Public.Helpers;
import Public.Variables;
import Retrofit.APIs.IApiFactorRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.DownloadModel;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DownloadService extends Service {

    //private final String ERROR_RESPONSE_NOT_EXIST="مشکلی در یافتن فایل رخ داده است، دوباره تلاش نمایید ...";

    private final String NOTIFICATION_CHANNEL_ID = "com.gogcompany.factorsaz.downloadService";
    private final String CHANNEL_NAME = "Download service";


    public static final String IntentUriPath = "DownloadedPathUri";
    public static final String IntentFileName = "DownloadedFileName";



    DownloadModel _download;
    private NotificationManager _notificationManager;
    private NotificationChannel _notificationChannel;



    OnDownloadFactorClient _onDownloadFactorClient;

    ResponseBody _body ;
    String _fileName="";
    int _requestDownloadId;


    @Override
    public void onCreate() {
        _notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT>= Build.VERSION_CODES.O){
            _notificationChannel = new NotificationChannel(NOTIFICATION_CHANNEL_ID, CHANNEL_NAME , NotificationManager.IMPORTANCE_HIGH);
            _notificationManager.createNotificationChannel(_notificationChannel);
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }



    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        _download = (DownloadModel) intent.getExtras().getSerializable("downloadModel");
        _requestDownloadId= (int) System.currentTimeMillis();
        startNotification();
        readyResponseDownloadFile(new OnDownloadFactorClient() {
            @Override
            public void onSuccess() {
                if (_body != null){
                    DownloadFile();
                }
            }

            @Override
            public void notExist() {
                finishForegroundWithError();
            }
        });
        return START_NOT_STICKY;
    }




    public void DownloadFile(){
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    int count;
                    byte data[] = new byte[1024 * 4];
                    long fileSize = _body.contentLength();
                    InputStream bis = new BufferedInputStream(_body.byteStream(), 1024 * 8);
                    File outputFile = Helpers.getFileInAppFactorsDirectory(_fileName);
                    //File outputFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), _fileName);
                    long total = 0;
                    long startTime = System.currentTimeMillis();
                    int timeCount = 1;
                    int totalFileSize = (int) (fileSize / (Math.pow(1024, 2)));

                    OutputStream output = new FileOutputStream(outputFile);
                    while ((count = bis.read(data)) != -1) {
                        total += count;
                        double current = Math.round(total / (Math.pow(1024, 2)));
                        int progress = (int) ((total * 100) / fileSize);
                        long currentTime = System.currentTimeMillis() - startTime;
                        _download.setTotalFileSize(totalFileSize);
                        if (currentTime > 1000L * timeCount) {
                            _download.setCurrentFileSize((int) current);
                            _download.setProgress(progress);
                            setProgressDownloadNotification();
                            timeCount++;
                        }
                        output.write(data, 0, count);

                    }
                    _download.setProgress(totalFileSize);
                    _download.setProgress(100);

                    onDownloadComplete();
                    output.flush();
                    output.close();
                    bis.close();
                }
                catch (Exception e){
                    finishForegroundWithError();
                    downloadWithDownloadManager();
                }
                finally {
                    finishForegroundService(false);
                }
            }
        });

        thread.start();

    }

    private void downloadWithDownloadManager(){
        ModelAuth modelAuth =new ModelAuth(getApplicationContext());
        String url = Variables.WebDownloadFactor + _download.getResNum();
        UrlDownloaderService urlDownloaderService = new UrlDownloaderService(getApplicationContext() , url , _download.getResNum() , modelAuth);
        String textComplete = urlDownloaderService.startDownload();
    }




    @Override
    public void onTaskRemoved(Intent rootIntent) {
        if (_notificationManager!= null){
            _notificationManager.cancel(0);
        }
    }



    private void startNotification(){
        Notification notification = getNotification(" دانلود" , "در حال شروع دانلود فایل" , false);
        startForeground( _requestDownloadId, notification);
    }


    private void setProgressDownloadNotification(){
        Notification notification = getNotification(" دانلود" , "در حال دانلود "+ _download.getCurrentFileSize() + " از " + _download.getTotalFileSize() +" MB" , false);
        updateNotificationManager(notification);
    }

    private void onDownloadComplete(){
        Notification notification = getNotification(" اتمام دانلود" , " دانلود فایل  " +_fileName+"تمام شد " , true);
        updateNotificationManager(notification);
    }



    private Notification getNotification(String title , String text , boolean finished){

        //Intent intent=new Intent(DownloadManager.ACTION_VIEW_DOWNLOADS);
        if (finished){
            File file = Helpers.getFileInAppFactorsDirectory(_fileName);
            Uri uriPdfPath = FileProvider.getUriForFile(this, BuildConfig.APPLICATION_ID + ".provider",file);
            Intent pdfOpenIntent = new Intent(Intent.ACTION_VIEW);
            pdfOpenIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            pdfOpenIntent.setClipData(ClipData.newRawUri("", uriPdfPath));
            pdfOpenIntent.setDataAndType(uriPdfPath, "application/pdf");
            pdfOpenIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION |  Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
            PendingIntent pendingIntent = PendingIntent.getActivity(this, (int) _requestDownloadId, pdfOpenIntent, PendingIntent.FLAG_MUTABLE);

            Intent intent = new Intent("android.intent.action.DOWNLOAD_COMPLETE");
            intent.putExtra(DownloadService.IntentUriPath,uriPdfPath.toString());
            intent.putExtra(DownloadService.IntentFileName,_fileName);
            sendBroadcast(intent);

            return new NotificationCompat.Builder(this , NOTIFICATION_CHANNEL_ID)
                    .setSmallIcon(R.drawable.icon_download_black)
                    .setContentTitle(title)
                    .setContentText(text)
                    .setContentIntent(pendingIntent)
                    .setProgress(100 , _download.getProgress() , false)
                    .build();
        }

        return new NotificationCompat.Builder(this , NOTIFICATION_CHANNEL_ID)
                .setSmallIcon(R.drawable.icon_download_black)
                .setContentTitle(title)
                .setContentText(text)
                .setProgress(100 , _download.getProgress() , false)
                .build();

    }

    private void updateNotificationManager(Notification notification){
        if (_notificationManager != null){
            _notificationManager.notify( _requestDownloadId, notification);
        }
    }



    private void finishForegroundWithError(){
        finishForegroundService(true);
        stopSelf();
    }

    private void finishForegroundService(boolean removeNotification){
        stopForeground(removeNotification);
    }




    private void readyResponseDownloadFile(OnDownloadFactorClient onDownloadFactorClient){
        _onDownloadFactorClient = onDownloadFactorClient;

        NetworkContext.ApiFactorRequest(this).DownloadUserFactor(_download.getResNum()).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.body() != null){
                    _body = response.body();
                    _fileName = _download.getResNum()+".pdf";
                    _onDownloadFactorClient.onSuccess();
                }
                else {
                    _onDownloadFactorClient.notExist();
                }
            }
            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                _onDownloadFactorClient.notExist();
            }
        });
    }

    public interface OnDownloadFactorClient {
        void onSuccess();
        void notExist();
    }

}
