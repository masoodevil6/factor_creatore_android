package com.gogCompany.factorsaz.Activities.Home.Fragments.Image;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;

import androidx.annotation.Nullable;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

import java.io.File;

public interface IImageFactorContract {


    interface ImageFactorFactorView extends BaseView {
        void showImageSelectedForLogo(Uri logoFile , String fileName);
        void showNotExistImageForLogo();
        void showStateBtnDeleteLogoImageClient(boolean stateBtn);
        void ShowOrHideBtnSaveImageLogo(boolean show);

        void showImageSelectedForMohr(Uri mohrFile , String fileName);
        void showNotExistImageForMohr();
        void showStateBtnDeleteMohrImageClient(boolean stateBtn);
        void ShowOrHideBtnSaveImageMohr(boolean show);
    }

    interface ImageFactorPresenter extends BasePresenter<IImageFactorContract.ImageFactorFactorView> {
        void gotoChooseFileImageLogo();
        void gotoChooseFileImageMohr();

        void requestDeleteImageLogoClient();
        void requestDeleteMohrLogoClient();

        void getResultSelectedImageFactor(int requestCode, int resultCode, @Nullable Intent data);
        void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults);
    }

}
