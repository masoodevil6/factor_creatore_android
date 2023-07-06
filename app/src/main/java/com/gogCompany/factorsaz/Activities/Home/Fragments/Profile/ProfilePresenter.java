package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;


import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client.ClientFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.ConfirmLoginModel;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm.IConfirmLoginContract;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register.RegisterLoginFragment;


import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register.RegisterLoginModel;
import com.gogCompany.factorsaz.BroadcastReceivers.SmsReceiver;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.auth.api.phone.SmsRetrieverClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

import Public.Helpers;
import Public.Variables;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;


public class ProfilePresenter extends ProfileModel implements IProfileContract.ProfilePresenter {


    /// ----------------------------------
    /// register_fragment
    /// ----------------------------------
    ButtonSubmitData _buttonSubmitDataRegister;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    RegisterEmailOrPhoneClientModel dataRegister;



    /// ----------------------------------
    /// confirm_fragment
    /// ----------------------------------
    boolean cancelRegister = false;
    SmsReceiver _smsReceiver;
    ButtonSubmitData _buttonSubmitData;
    ButtonSubmitData _buttonResendOtpCodeData;
    Timer _timer;
    RegisterEmailOrPhoneClientModel _dataRegister;





    /// ----------------------------------
    /// client_fragment
    /// ----------------------------------


    private final int FRAGMENT_LOGIN = 0;
    private final int FRAGMENT_CLIENT = 1;

    int _statusFragmentGroup = 0;







    Context _context;
    Activity _activity;
    String _textErrorMsg;

    public ProfilePresenter(
            Context context, Activity activity , String textErrorMsg,
            View _layoutBtnSubmitRegister ,
            View _layoutBtnSubmitConfirm, View _layoutBtnResendOtp
    ) {
        super(context);
        _context = context;
        _activity = activity;
        _textErrorMsg = textErrorMsg;



        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);


        /// ----------------------------------
        /// register_fragment
        /// ----------------------------------
        _buttonSubmitDataRegister = new ButtonSubmitData(
                _layoutBtnSubmitRegister,
                context.getString(R.string.button_loginActivity_submitRegister),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.onClickSubmitData();
                    }
                });





        /// ----------------------------------
        /// confirm_fragment
        /// ----------------------------------
        _buttonSubmitData = new ButtonSubmitData(
                _layoutBtnSubmitConfirm,
                context.getString(R.string.button_loginActivity_submitOtp),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.onClickSubmitDataOtpCode();
                    }
                });

        _buttonResendOtpCodeData = new ButtonSubmitData(
                _layoutBtnResendOtp,
                context.getString(R.string.button_loginActivity_resendSubmitOtpCode),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        resendOtpCodeToClient();
                    }
                });
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);





        /// ----------------------------------
        /// client_fragment
        /// ----------------------------------


    }








    @Override
    public void onAttach(IProfileContract.ProfileView view) {
        _view = view;
        startAttachFragment();
    }


    public void startAttachFragment() {
        if (_view != null){
            if (checkLoginClient()){
                startFragmentClient();
            }
            else {
                startFragmentRegisterLogin();
            }
        }
    }

    @Override
    public void checkAttachFragment() {
        if (_view != null){
            if (checkLoginClient() && _statusFragmentGroup !=FRAGMENT_CLIENT){
                startFragmentClient();
            }
            else if (!checkLoginClient() && _statusFragmentGroup != FRAGMENT_LOGIN){
                startFragmentRegisterLogin();
            }
        }
    }









    /// ----------------------------------
    /// register_fragment
    /// ----------------------------------

    private void startFragmentRegisterLogin(){
        cancelSmsReceiver();
        _statusFragmentGroup = FRAGMENT_LOGIN;

        if (_view != null){
            _view.showRegisterFragment();
        }
    }


    @Override
    public void gotoRulesActivity() {
        if (_view != null){
            _intentBetweenActivity.goToRuleActivity();
        }
    }

    @Override
    public void submitEmailOrPhoneClient(String emailOrPhone) {
        if (_view != null){
            _buttonSubmitDataRegister.showProgress();
            sendRegisterDataClient(
                    emailOrPhone,
                    new RegisterLoginModel.OnSendRegisterDataClient() {
                        @Override
                        public void onRegisterFinish(RegisterEmailOrPhoneClientModel data) {
                            _buttonSubmitDataRegister.showButton();
                            _dataRegister = data;
                            startFragmentConfirmLogin();
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _buttonSubmitDataRegister.showButton();
                            _popUpWindowMassage.showMassage(errorMsg);
                        }
                    });
        }
    }









    /// ----------------------------------
    /// confirm_fragment
    /// ----------------------------------

    private void startFragmentConfirmLogin(){
        cancelSmsReceiver();
        _statusFragmentGroup = FRAGMENT_LOGIN;

        if (_view != null){
            _view.showConfirmFragment();
            readyDataConfirm();
        }
    }

    @Override
    public void goBackToRegisterLogin(){
        if (_view != null){
            _dataRegister = new RegisterEmailOrPhoneClientModel();
            startFragmentRegisterLogin();
        }
    }

    public void readyDataConfirm() {
        readyInfoTitleOtpView();
        readyTimerView();

        if (_dataRegister.getOtpSend() != null && !_dataRegister.getOtpSend().equals("")){
            onStartBroadcastRetrieverSms();
            startServiceSmsReceiver();
        }
    }

    private void readyInfoTitleOtpView() {
        if (_view != null){
            int otyType = _dataRegister.getOtpType();
            String otpTitle = "";
            String inputLogin = _dataRegister.getInputLogin();
            if (otyType == 0){
                otpTitle = _context.getString(R.string.textView_loginActivity_stateInputLoginPhone);
            }
            else if (otyType == 1){
                otpTitle = _context.getString(R.string.textView_loginActivity_stateInputLoginEmail);
            }
            _view.onReadyRegisterClient(otpTitle+" "+inputLogin);
        }
    }

    private void readyTimerView() {
        if (_view != null){
            _timer = new Timer();
            long timeNow = System.currentTimeMillis();
            long timeEnd = timeNow + _dataRegister.getTimerDown();

            _timer.schedule(new TimerTask() {
                @Override
                public void run() {

                    long timeNow = System.currentTimeMillis();
                    String otpTimer = "";
                    String otpTimerTitle = _context.getString(R.string.textView_loginActivity_stateTimerOtpCode);
                    String otpTimerMinute = _context.getString(R.string.textView_loginActivity_stateTimerMinuteOtpCode)+ " ";
                    String otpTimerSecond = _context.getString(R.string.textView_loginActivity_stateTimerSecondOtpCode)+ " ";

                    long distance = timeEnd - timeNow;

                    if (distance > 0)
                    {
                        int minutes = (int) Math.floor((distance % (1000 * 60 * 60)) / (1000 * 60));
                        int seconds = (int) Math.floor((distance % (1000 * 60)) / 1000);

                        if (minutes == 0)
                        {
                            otpTimer = otpTimerTitle  + " " + seconds + " " + otpTimerSecond ;
                        }
                        else
                        {
                            otpTimer = otpTimerTitle  + " " + minutes + " " + otpTimerMinute  + " " + seconds  + " " + otpTimerSecond;
                        }

                        String finalOtpTimer = otpTimer;
                        ((Activity) _context).runOnUiThread(new TimerTask() {
                            @Override
                            public void run() {
                                if (_view != null){
                                    _view.onGetTimerConfirm(finalOtpTimer);
                                }
                            }
                        });

                    }

                    else
                    {
                        ((Activity) _context).runOnUiThread(new TimerTask() {
                            @Override
                            public void run() {
                                if (_view != null){
                                    _view.onFinishTimerConfirm();
                                }
                            }
                        });
                        _timer.cancel();
                    }
                }
            } , 0 , 1000);
        }
    }

    @Override
    public void submitOtpCodeClient(String otpCode) {
        if (_view != null){
            _buttonSubmitData.showProgress();
            setOnSendConfirmDataClient(_dataRegister.getToken(), otpCode,
                    new ConfirmLoginModel.OnSendConfirmDataClient() {
                        @Override
                        public void onRegisterFinish() {
                            startFragmentClient();
                            _buttonSubmitData.showButton();
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _buttonSubmitData.showButton();
                            _popUpWindowMassage.showMassage(errorMsg);
                        }
                    });
        }
    }

    private void resendOtpCodeToClient() {
        if (_view != null){
            _buttonResendOtpCodeData.showProgress();
            setOnReSendOtpCodeClient(_dataRegister.getToken(),
                    new ConfirmLoginModel.OnReSendOtpCodeClient() {
                        @Override
                        public void onRegisterFinish(RegisterEmailOrPhoneClientModel dataRegister) {
                            _dataRegister = dataRegister;
                            readyTimerView();
                            _view.onFinishResendOtpConfirm();
                            startServiceSmsReceiver();
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _buttonSubmitData.showButton();
                            _popUpWindowMassage.showMassage(errorMsg);
                        }
                    });
        }
    }

    private void startServiceSmsReceiver() {
        if (_view != null){
            Log.d("log", "phone num: " + _dataRegister.getOtpSend());
            SmsRetrieverClient client = SmsRetriever.getClient(Objects.requireNonNull(_context));
            client.startSmsUserConsent(_dataRegister.getOtpSend())
                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void aVoid) {
                            Log.d("log", "onSuccess: startServiceSmsReceiver ");
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Log.d("log", "onFailure: startServiceSmsReceiver ");
                        }
                    });
        }
    }

    private void onStartBroadcastRetrieverSms(){
        if (_view != null){
            _smsReceiver = new SmsReceiver();
            _smsReceiver._smsBroadcastListener = new SmsReceiver.SmsBroadcastListener() {
                @Override
                public void onSuccess(Intent intent) {
                    _intentBetweenActivity.startActivityForResultSmsReceiver(intent , _activity);
                }

                @Override
                public void error() {
                    Log.d("log", "error: onStartBroadcastRetrieverSms");
                }
            };

            IntentFilter intentFilter = new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION);
            _activity.registerReceiver(_smsReceiver , intentFilter);
            cancelRegister = false;
        }
    }

    @Override
    public void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data){
        if (_view != null){
            if (requestCode == Variables.ResultSmsBroadcastReceiver && resultCode == Activity.RESULT_OK && data != null){
                String msg = data.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE);
                String otp = Helpers.getOtpCodeFromMessage(msg , 6);
                _view.setOtpSmsToEditText(otp);
            }
        }
    }







    /// ----------------------------------
    /// client_fragment
    /// ----------------------------------
    private void startFragmentClient(){
        cancelSmsReceiver();
        _statusFragmentGroup = FRAGMENT_CLIENT;

        if (_view != null){
            _view.showClientFragment();
            readyDataClient();
        }
    }
    public void readyDataClient() {
        if (_timer != null){
            _timer.cancel();
        }
        _view.getUserEmail(getClientEmailConnected());
    }











    @Override
    public void onDetach() {
        if (_view != null){
            _view= null;
        }
        cancelSmsReceiver();
    }

    private void cancelSmsReceiver(){
        if (_timer != null){
            _timer.cancel();
        }
        if (_smsReceiver != null && !cancelRegister){
            _activity.unregisterReceiver(_smsReceiver);
            cancelRegister = true;
        }
    }



}
