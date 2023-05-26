package com.gogCompany.factorsaz.Activities.Home.Fragments.Image;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.OpenableColumns;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.RequestRunTimePermission;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import java.io.File;

import Public.Helpers;
import Public.Variables;

public class ImageFactorPresenter extends ImageFactorModel  implements IImageFactorContract.ImageFactorPresenter {

    RequestRunTimePermission _requestRunTimePermissionForLogoChoose , _requestRunTimePermissionForMohrChoose;
    IImageFactorContract.ImageFactorFactorView _view;
    ButtonSubmitData _buttonSaveLogoImage , _buttonSaveMohrImage;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    DialogConfirmDelete _dialogConfirmDelete;

    Uri fileLogo = null;
    Uri fileMohr = null;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ImageFactorPresenter(Context context, FragmentActivity activity , View layoutBtnSaveLogo , View layoutBtnSaveMohr) {
        super(context);
        _context = context;
        _activity = activity;

        _buttonSaveLogoImage = new ButtonSubmitData(
                layoutBtnSaveLogo,
                context.getString(R.string.textView_homeActivity_btnSaveImageFactor),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        SaveImageLogoFile();
                    }
                });
        _buttonSaveMohrImage = new ButtonSubmitData(
                layoutBtnSaveMohr,
                context.getString(R.string.textView_homeActivity_btnSaveImageFactor),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        SaveImageMohrFile();
                    }
                });
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);

        _requestRunTimePermissionForLogoChoose = new RequestRunTimePermission(
                Variables.PERMISSION_STORAGE ,
                Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_LOGO,
                _context ,
                _activity ,
                _context.getString(R.string.Messages_titleGetPermissionStorage)
        );

        _requestRunTimePermissionForMohrChoose = new RequestRunTimePermission(
                Variables.PERMISSION_STORAGE ,
                Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_IMAGE_FRAGMENT_MOHR,
                _context ,
                _activity ,
                _context.getString(R.string.Messages_titleGetPermissionStorage)
        );

        _dialogConfirmDelete = new DialogConfirmDelete(context);
    }




    @Override
    public void onAttach(IImageFactorContract.ImageFactorFactorView view) {
        _view = view;

        getDefaultImageLogo();
        getDefaultImageMohr();

        _view.ShowOrHideBtnSaveImageLogo(false);
        _view.ShowOrHideBtnSaveImageMohr(false);
    }


    private void getDefaultImageLogo(){
        if (_view != null){
            String logoName = getLogoNameSaved();
            Uri logoUri = Helpers.getPathFileMohrInAppImagesDirectory(_context , logoName);
            boolean existBtn = false;
            if (logoUri != null){
                existBtn = true;
                _view.showImageSelectedForLogo(logoUri , "");
            }
            else {
                _view.showNotExistImageForLogo();
            }
            _view.showStateBtnDeleteLogoImageClient(existBtn);
        }
    }


    private void getDefaultImageMohr(){
        if (_view != null){
            String mohrName = getMohrNameSaved();
            Uri mohrUri = Helpers.getPathFileMohrInAppImagesDirectory(_context , mohrName);
            boolean existBtn = false;
            if (mohrUri != null){
                existBtn = true;
                _view.showImageSelectedForMohr(mohrUri , "");
            }
            else {
                _view.showNotExistImageForMohr();
            }
            _view.showStateBtnDeleteMohrImageClient(existBtn);
        }
    }


    private void SaveImageLogoFile() {
        if (_view != null){
            if (_requestRunTimePermissionForLogoChoose.checkRequestExist()){
                if (fileLogo != null && _requestRunTimePermissionForLogoChoose.checkRequestExist()){
                    _buttonSaveLogoImage.showProgress();
                    String destinationDir = Helpers.getImagesAppDirectory();

                    Helpers.saveFile(
                            _context , fileLogo,
                            destinationDir, null  , getLogoNameSaved() , ".png" ,
                            new Helpers.OnCopySaveFile() {
                                @Override
                                public void onSaveSuccess(String fileName) {
                                    setNewLogoFileName(fileName);
                                    _buttonSaveLogoImage.showButton();
                                    fileLogo=null;
                                    getDefaultImageLogo();
                                    _view.ShowOrHideBtnSaveImageLogo(false);
                                }

                                @Override
                                public void onError() {
                                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorInResponse));
                                    _buttonSaveLogoImage.showButton();
                                }
                            });
                }
                else {
                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorNotSelectedFileImage));
                    _view.ShowOrHideBtnSaveImageLogo(false);
                }
            }
        }
    }

    private void SaveImageMohrFile() {
        if (_view != null){
            if (_requestRunTimePermissionForMohrChoose.checkRequestExist()){
                if (fileMohr != null  ){
                    _buttonSaveMohrImage.showProgress();
                    String destinationDir = Helpers.getImagesAppDirectory();

                    Helpers.saveFile(
                            _context , fileMohr,
                            destinationDir, null , getMohrNameSaved() , ".png" ,
                            new Helpers.OnCopySaveFile() {
                                @RequiresApi(api = Build.VERSION_CODES.KITKAT)
                                @Override
                                public void onSaveSuccess(String fileName) {
                                    setNewMohrFileName(fileName);
                                    _buttonSaveMohrImage.showButton();
                                    fileMohr = null;
                                    getDefaultImageMohr();
                                    _view.ShowOrHideBtnSaveImageMohr(false);
                                }

                                @Override
                                public void onError() {
                                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorInResponse));
                                    _buttonSaveMohrImage.showButton();
                                }
                            });
                }
                else {
                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorNotSelectedFileImage));
                    _view.ShowOrHideBtnSaveImageMohr(false);
                }
            }
        }
    }

    @Override
    public void gotoChooseFileImageLogo() {
        if (_view != null){
            _intentBetweenActivity.goToGalleryForSelectImageFactorForResult(true , _activity);
        }
    }

    @Override
    public void gotoChooseFileImageMohr() {
        if (_view != null){
            _intentBetweenActivity.goToGalleryForSelectImageFactorForResult(false , _activity);
        }
    }

    @Override
    public void requestDeleteImageLogoClient() {
        if (_view != null){
            _dialogConfirmDelete.show( new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                @Override
                public void doDelete() {
                    _dialogConfirmDelete.ShowLoadingDialog();
                    setDeleteLogoFileName();
                    getDefaultImageLogo();
                    _dialogConfirmDelete.DismisDialog();

                }
            });
        }
    }

    @Override
    public void requestDeleteMohrLogoClient() {
        if (_view != null){
            _dialogConfirmDelete.show( new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                @Override
                public void doDelete() {
                    _dialogConfirmDelete.ShowLoadingDialog();
                    setDeleteMohrFileName();
                    getDefaultImageMohr();
                    _dialogConfirmDelete.DismisDialog();
                }
            });
        }
    }

    @SuppressLint("Range")
    @Override
    public void getResultSelectedImageFactor(int requestCode, int resultCode, @Nullable Intent data) {
        if (_view != null){
            if (resultCode == Activity.RESULT_OK){
                if (requestCode == Variables.REQUEST_CODE_CHOOSE_LOGO_FACTOR_FILE){
                    fileLogo = data.getData();
                    String fileName = Helpers.getFileName(_context , fileLogo);
                    _view.showImageSelectedForLogo(fileLogo , fileName);
                    _view.ShowOrHideBtnSaveImageLogo(true);
                }
                else if (requestCode == Variables.REQUEST_CODE_CHOOSE_MOHR_FACTOR_FILE){
                    fileMohr = data.getData();
                    String fileName = Helpers.getFileName(_context , fileMohr);
                    _view.showImageSelectedForMohr(fileMohr , fileName);
                    _view.ShowOrHideBtnSaveImageMohr(true);
                }
            }
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (_view != null){
            if (_requestRunTimePermissionForLogoChoose.onRequestPermissionsResult(requestCode , permissions , grantResults )){
                SaveImageLogoFile();
            }
            else if (_requestRunTimePermissionForMohrChoose.onRequestPermissionsResult(requestCode , permissions , grantResults )){
                SaveImageMohrFile();
            }
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }

}
