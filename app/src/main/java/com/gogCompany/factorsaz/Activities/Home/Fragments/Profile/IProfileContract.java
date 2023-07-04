package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.content.Intent;

import androidx.annotation.Nullable;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public interface IProfileContract {

    interface ProfileView extends BaseView {

        void showRegisterFragment();
        void showConfirmFragment();
        void showClientFragment();



        /// ----------------------------------
        /// register_fragment
        /// ----------------------------------
        void onClickSubmitData();



        /// ----------------------------------
        /// confirm_fragment
        /// ----------------------------------
        void onReadyRegisterClient(String inputLoginClient);
        void onGetTimerConfirm(String timer);
        void onFinishTimerConfirm();
        void onFinishResendOtpConfirm();
        void onClickSubmitDataOtpCode();
        void setOtpSmsToEditText(String otp);




        /// ----------------------------------
        /// client_fragment
        /// ----------------------------------
        void getUserEmail(String userEmail);




    }

    interface ProfilePresenter extends BasePresenter<IProfileContract.ProfileView> {


        void checkAttachFragment();



        /// ----------------------------------
        /// register_fragment
        /// ----------------------------------
        void submitEmailOrPhoneClient(String emailOrPhone);
        void gotoRulesActivity();




        /// ----------------------------------
        /// confirm_fragment
        /// ----------------------------------
        void goBackToRegisterLogin();

        void submitOtpCodeClient(String otpCode);

        void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data);





        /// ----------------------------------
        /// client_fragment
        /// ----------------------------------

    }

}
