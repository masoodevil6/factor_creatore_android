package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm;

import android.content.Intent;

import androidx.annotation.Nullable;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IConfirmLoginContract {

    interface ConfirmLoginView extends BaseView {
        void onReadyRegisterClient(String inputLoginClient);
        void onGetTimerConfirm(String timer);
        void onFinishTimerConfirm();
        void onFinishResendOtpConfirm();
        void onClickSubmitDataOtpCode();
        void onFinishConfirmClient();

        void setOtpSmsToEditText(String otp);
    }

    interface ConfirmLoginPresenter extends BasePresenter<IConfirmLoginContract.ConfirmLoginView> {
        void submitOtpCodeClient(String otpCode);

        void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data);
    }

}
