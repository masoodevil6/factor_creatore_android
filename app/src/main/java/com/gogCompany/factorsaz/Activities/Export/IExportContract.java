package com.gogCompany.factorsaz.Activities.Export;

import androidx.annotation.NonNull;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IExportContract {

    interface ExportView extends BaseView {
        void cancelExportFactor();
        void getDataStepFragment(int step  , int ColorWhite  , int ColorItemNotSelected , int ColorItemSelected);
    }

    interface ExportPresenter extends BasePresenter<IExportContract.ExportView> {
        boolean onBackPressed();
        void onRequestPermissionsResultInFragmentCompleteFactor(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults);
        void goToHome();
    }

}
