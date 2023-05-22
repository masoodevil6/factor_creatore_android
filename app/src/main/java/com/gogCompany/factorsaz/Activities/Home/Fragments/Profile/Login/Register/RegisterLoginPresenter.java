package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register;

import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public class RegisterLoginPresenter extends RegisterLoginModel
        implements IRegisterLoginContract.RegisterLoginPresenter {

    Context _context;
    ButtonSubmitData _buttonSubmitData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public RegisterLoginPresenter(Context context , View _layoutBtnSubmit){
        super(context);
        _context = context;
        _popUpWindowMassage = new PopUpWindowMassage(_context);

        _buttonSubmitData = new ButtonSubmitData(
                _layoutBtnSubmit,
                context.getString(R.string.button_loginActivity_submitRegister),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.onClickSubmitData();
                    }
                });
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IRegisterLoginContract.RegisterLoginView view) {
        _view = view;
    }


    @Override
    public void submitEmailOrPhoneClient(String emailOrPhone) {
        if (_view != null){
            _buttonSubmitData.showProgress();
            sendRegisterDataClient(
                    emailOrPhone,
                    new OnSendRegisterDataClient() {
                        @Override
                        public void onRegisterFinish(RegisterEmailOrPhoneClientModel data) {
                            _buttonSubmitData.showButton();
                            _view.onFinishRequestRegisterClient(data);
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
    public void gotoRulesActivity() {
        if (_view != null){
            _intentBetweenActivity.goToRuleActivity();
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view= null;
        }
    }


}
