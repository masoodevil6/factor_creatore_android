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
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import java.io.File;

import Public.Helpers;
import Public.Variables;

public class ImageFactorPresenter extends ImageFactorModel  implements IImageFactorContract.ImageFactorPresenter {

    IImageFactorContract.ImageFactorFactorView _view;
    ButtonSubmitData _buttonSaveLogoImage , _buttonSaveMohrImage;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;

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

    }





    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    @Override
    public void onAttach(IImageFactorContract.ImageFactorFactorView view) {
        _view = view;

        getDefaultImageLogo();
        getDefaultImageMohr();
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private void getDefaultImageLogo(){
        String logoName = getLogoNameSaved();
        Uri logoUri = Helpers.getPathFileMohrInAppImagesDirectory(_context , logoName);
        if (logoUri != null){
            _view.showImageSelectedForLogo(logoUri , "");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private void getDefaultImageMohr(){
        String mohrName = getMohrNameSaved();
        Uri mohrUri = Helpers.getPathFileMohrInAppImagesDirectory(_context , mohrName);
        if (mohrUri != null){
            _view.showImageSelectedForMohr(mohrUri , "");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    private void SaveImageLogoFile() {
        //File destination = Helpers.getUriFileLogoInAppImagesDirectory(_context);
        if (fileLogo != null){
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
        }
    }

    private void SaveImageMohrFile() {
        if (fileMohr != null){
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
        }
    }

    @Override
    public void gotoChooseFileImageLogo() {
        _intentBetweenActivity.goToGalleryForSelectImageFactorForResult(true , _activity);
    }

    @Override
    public void gotoChooseFileImageMohr() {
        _intentBetweenActivity.goToGalleryForSelectImageFactorForResult(false , _activity);
    }

    @SuppressLint("Range")
    @Override
    public void getResultSelectedImageFactor(int requestCode, int resultCode, @Nullable Intent data) {
        if (resultCode == Activity.RESULT_OK){
            if (requestCode == Variables.REQUEST_CODE_CHOOSE_LOGO_FACTOR_FILE){
                fileLogo = data.getData();
                String fileName = Helpers.getFileName(_context , fileLogo);
                _view.showImageSelectedForLogo(fileLogo , fileName);
            }
            else if (requestCode == Variables.REQUEST_CODE_CHOOSE_MOHR_FACTOR_FILE){
                fileMohr = data.getData();
                String fileName = Helpers.getFileName(_context , fileMohr);
                _view.showImageSelectedForMohr(fileMohr , fileName);
            }
        }
    }

    @Override
    public void onDetach() {
        _view = null;
    }

}
