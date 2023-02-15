package com.gogCompany.factorsaz.Activities.Subscribe.InfoAndForms;

import android.content.Intent;

import androidx.annotation.Nullable;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IInfoSubscribeContract {

    interface InfoSubscribeView extends BaseView {
        void startLoadingFormInfoSubscribe();
        void finishLoadingFormInfoSubscribe();
        void hideFormInfoSubscribe();
        void onGetDataSubscribe(String subscribeTitle , String subscribeDescription , String subscribeDuration , long offPrice , String realPriceText, String totalPriceText , boolean isActive);
    }

    interface InfoSubscribePresenter extends BasePresenter<IInfoSubscribeContract.InfoSubscribeView> {
        void goToPaymentSubscribe();
        void getResultNewFactorActivity(int requestCode, int resultCode, @Nullable Intent data);
        void goToHome();
    }

}
