package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Confirm;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import java.util.Timer;
import java.util.TimerTask;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class ConfirmLoginPresenter extends ConfirmLoginModel implements IConfirmLoginContract.ConfirmLoginPresenter {

    Context _context;
    ButtonSubmitData _buttonSubmitData;
    ButtonSubmitData _buttonResendOtpCodeData;
    RegisterEmailOrPhoneClientModel _dataRegister;
    PopUpWindowMassage _popUpWindowMassage;
    Timer _timer;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ConfirmLoginPresenter(Context context, View _layoutBtnSubmit, View _layoutBtnResendOtp , RegisterEmailOrPhoneClientModel dataRegister){
        super(context);
        _context = context;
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

    }



    @Override
    public void onAttach(IConfirmLoginContract.ConfirmLoginView view) {
        _view = view;
        readyInfoTitleOtpView();
        readyTimerView();
    }

    private void readyInfoTitleOtpView() {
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

    private void readyTimerView() {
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


    @Override
    public void submitOtpCodeClient(String otpCode) {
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


    private void resendOtpCodeToClient() {
        _buttonResendOtpCodeData.showProgress();
        setOnReSendOtpCodeClient(_dataRegister.getToken(),
                new OnReSendOtpCodeClient() {
                    @Override
                    public void onRegisterFinish(RegisterEmailOrPhoneClientModel dataRegister) {
                        _dataRegister = dataRegister;
                        readyTimerView();
                        _view.onFinishResendOtpConfirm();
                    }

                    @Override
                    public void onError(String errorMsg) {
                        _buttonSubmitData.showButton();
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                });
    }


    @Override
    public void onDetach() {
        _timer.cancel();
        _view= null;
    }


}
