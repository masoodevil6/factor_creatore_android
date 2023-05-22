package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.BroadcastReceivers.SmsReceiver;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import Public.Helpers;
import Public.Variables;
import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class ConfirmLoginPresenter extends ConfirmLoginModel implements IConfirmLoginContract.ConfirmLoginPresenter {

    SmsReceiver _smsReceiver;

    ButtonSubmitData _buttonSubmitData;
    ButtonSubmitData _buttonResendOtpCodeData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    Timer _timer;

    Context _context;
    Activity _activity;
    RegisterEmailOrPhoneClientModel _dataRegister;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ConfirmLoginPresenter(Context context , Activity activity, View _layoutBtnSubmit, View _layoutBtnResendOtp , RegisterEmailOrPhoneClientModel dataRegister){
        super(context);
        _context = context;
        _activity = activity;
        _dataRegister = dataRegister;
        _popUpWindowMassage = new PopUpWindowMassage(_context);

        _buttonSubmitData = new ButtonSubmitData(
                _layoutBtnSubmit,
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
    }



    @Override
    public void onAttach(IConfirmLoginContract.ConfirmLoginView view) {
        _view = view;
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
                    new OnSendConfirmDataClient() {
                        @Override
                        public void onRegisterFinish() {
                            _view.onFinishConfirmClient();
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
                    new OnReSendOtpCodeClient() {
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


    @Override
    public void onDetach() {
        if (_view != null){
            _view= null;
        }
        if (_timer != null){
            _timer.cancel();
        }
        if (_smsReceiver != null){
            _activity.unregisterReceiver(_smsReceiver);
        }
    }

    private void startServiceSmsReceiver() {
        if (_view != null){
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
        }
    }


    @Override
    public void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data){
        if (_view != null){
            if (requestCode == Variables.ResultSmsBroadcastReceiver && resultCode == _activity.RESULT_OK && data != null){
                String msg = data.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE);
                String otp = Helpers.getOtpCodeFromMessage(msg , 6);
                _view.setOtpSmsToEditText(otp);
            }
        }
    }


}
