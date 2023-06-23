package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.BroadCast.BroadCastCompleteDownload;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.RequestRunTimePermission;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOnlineFactor;
import com.gogCompany.factorsaz.Services.UrlDownloaderService;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

import Public.Variables;
import Retrofit.Models.CodeOff.CodeOffPublic;
import Retrofit.Models.FactorAndProduct.UserFactorModel;


public class OnlineFactorsPresenter extends OnlineFactorModel implements IOnlineFactorsContract.OnlineFactorPresenter {

    RequestRunTimePermission _requestRunTimePermission;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    DialogConfirmDelete _dialogConfirmDelete;
    LoadingDataLayout loadingDataLayout;
    BroadCastCompleteDownload _broadCastCompleteDownload;

    RecyclerViewItemOnlineFactor _recyclerViewItemOnlineFactor;

    String _resNum="";
    String _downloadResNum = "";
    int _lastPositionRequestDownload = 0;

    Context _context;
    Activity _activity;
    View _checkNet;
    public OnlineFactorsPresenter(Context context , Activity activity , View checkNet){
        super(context);
        _context = context;
        _activity = activity;
        _checkNet = checkNet;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _dialogConfirmDelete = new DialogConfirmDelete(context);

        _requestRunTimePermission = new RequestRunTimePermission(
                Variables.PERMISSION_STORAGE ,
                Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_FACTOR_FRAGMENT,
                context ,
                activity ,
                context.getString(R.string.Messages_titleGetPermissionStorage)
        );

        loadingDataLayout=new LoadingDataLayout(context , _checkNet);

    }

    @Override
    public void onAttach(IOnlineFactorsContract.OnlineFactorView view) {
        _view = view;

        _broadCastCompleteDownload = new BroadCastCompleteDownload();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
        _context.registerReceiver(_broadCastCompleteDownload , intentFilter);

        if (checkLoginClient()){
            fetCodeOffPublicImage();
        }
    }

    private void fetCodeOffPublicImage() {
        setOnGetCodeOffPublicImage(new OnGetCodeOffPublicImage() {
            @Override
            public void onGetCodeOff(String imageCodeOffPublic) {
                _view.onGetImageCodeOffPublic(imageCodeOffPublic);
            }
        });
    }


    @Override
    public void getOnlineFactor(String resNum) {
        if (_view != null){
            _resNum = resNum;

            _view.loadingGetData();
            loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetListFactorClient(resNum,
                            new OnGetListFactorClient() {
                                @Override
                                public void onGetFactor(List<UserFactorModel> factor) {
                                    readyRecyclerViewItemOnlineFactors(factor);
                                    loadingDataLayout.finishLoadingData();
                                }
                                @Override
                                public void onError(String errorMsg, boolean Unauthenticated) {
                                    _popUpWindowMassage.showMassage(errorMsg);
                                    _view.finishLoadingData();
                                    if (Unauthenticated){
                                        _view.clientIsUnauthenticatedApp();
                                    }
                                    loadingDataLayout.showErrorLayout();
                                }
                            });
                }
            });
        }
    }

    private void readyRecyclerViewItemOnlineFactors(List<UserFactorModel> factor) {
        if (_view != null){
            boolean existFactor = false;
            if (factor.size() > 0){
                existFactor = true;
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            _recyclerViewItemOnlineFactor = new RecyclerViewItemOnlineFactor(_context, factor,
                    new RecyclerViewItemOnlineFactor.OnClickItemOnlineFactor() {
                        @Override
                        public void onClickVisitIcon(String resNum) {
                            _intentBetweenActivity.openFilePdfFactor(resNum);
                        }

                        @Override
                        public void onClickDownloadIcon(String resNum , int position) {
                            _lastPositionRequestDownload = position;
                            onCheckExistPermissionStorage(resNum);
                        }

                        @Override
                        public void onClickShareIcon(String resNum) {
                            _intentBetweenActivity.shareFilePdfFactor(resNum);
                        }

                        @Override
                        public void onClickFolderIcon() {
                            _intentBetweenActivity.openFolderStorageDownload();
                        }

                        @Override
                        public void onClickDeleteIcon(String resNum) {
                            _dialogConfirmDelete.show( new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                                @Override
                                public void doDelete() {
                                    _dialogConfirmDelete.ShowLoadingDialog();
                                    setOnDeleteItemOnlineFactor(resNum);
                                }
                            });
                        }
                    });
            _view.finishLoadingData();
            _view.onGetListOnlineFactors(_recyclerViewItemOnlineFactor , linearLayoutManager , existFactor);
        }
    }

    private void setOnDeleteItemOnlineFactor(String resNum) {
        if (_view != null){
            setOnDeleteFactorClient(resNum, _resNum, new OnDeleteFactorClient() {
                @Override
                public void onGetFactor(List<UserFactorModel> factor) {
                    _dialogConfirmDelete.ShowButtonDialog();
                    _dialogConfirmDelete.DismisDialog();
                    readyRecyclerViewItemOnlineFactors(factor);
                }

                @Override
                public void onError(String errorMsg , boolean Unauthenticated) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _dialogConfirmDelete.ShowButtonDialog();
                    if (Unauthenticated){
                        _view.clientIsUnauthenticatedApp();
                    }
                }
            });
        }
    }

    public void onCheckExistPermissionStorage(String downloadResNum) {
        if (_view != null){
            _downloadResNum = downloadResNum;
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

    @Override
    public boolean checkLoginClient() {
        if (_view != null){
            return super.checkLoginClient();
        }
        return false;
    }

    private void doDownloadFactorFromResNum(){
        if (_view != null){
            ModelAuth modelAuth = getModelHeaderLogin();
            String url = Variables.WebDownloadFactor + _downloadResNum;
            UrlDownloaderService urlDownloaderService = new UrlDownloaderService(_context , url , _downloadResNum , modelAuth);
            String textComplete = urlDownloaderService.startDownload();

            _broadCastCompleteDownload.setOnCompleteDownload(new BroadCastCompleteDownload.OnCompleteDownload() {
                @Override
                public void onFinishDownload(Uri uri) {
                    _recyclerViewItemOnlineFactor.notifyItemChanged(_lastPositionRequestDownload);
                    //getOnlineFactor(_resNum);
                    Snackbar snackbar = Snackbar.make(_checkNet, textComplete , Snackbar.LENGTH_LONG)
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
            //_intentBetweenActivity.startServiceDownloadFactor(_downloadResNum);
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
