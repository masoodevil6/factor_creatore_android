package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Retrofit.Models.Person.PersonInfo;

public class PersonPanelPresenter extends PersonPanelModel implements IPersonPanelContract.PersonPanelPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    ButtonSubmitData _buttonSubmitDataClient;
    IntentBetweenActivity _intentBetweenActivity;

    ButtonSubmitData _buttonSubmitDataPhone;
    ButtonSubmitData _buttonSubmitDataCodePhone;

    ButtonSubmitData _buttonSubmitDataEmail;
    ButtonSubmitData _buttonSubmitDataCodeEmail;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public PersonPanelPresenter(Context context , Activity activity , View layoutBtnSubmitClient ,
                                View layoutBtnSubmitPhone ,View layoutBtnSubmitCodePhone ,
                                View layoutBtnSubmitEmail ,View layoutBtnSubmitCodeEmail) {
        super(context);
        _context = context;
        _activity = activity;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);

        ///// =================================
        /// submit info client
        ///// =================================
        _buttonSubmitDataClient = new ButtonSubmitData(
                layoutBtnSubmitClient,
                context.getString(R.string.button_personPanelActivity_btnSubmitClient),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyForGetInfoClient();
                    }
                });



        ///// =================================
        /// submit verify phone
        ///// =================================
        _buttonSubmitDataPhone = new ButtonSubmitData(
                layoutBtnSubmitPhone,
                context.getString(R.string.button_personPanelActivity_btnSubmitPhone),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyForGetInputClientPhone();
                    }
                });

        _buttonSubmitDataCodePhone = new ButtonSubmitData(
                layoutBtnSubmitCodePhone,
                context.getString(R.string.button_personPanelActivity_btnSubmitCode),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyForGetCodeClientPhone();
                    }
                });



        ///// =================================
        /// submit verify email
        ///// =================================
        _buttonSubmitDataEmail = new ButtonSubmitData(
                layoutBtnSubmitEmail,
                context.getString(R.string.button_personPanelActivity_btnSubmitEmail),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyForGetInputClientEmail();
                    }
                });

        _buttonSubmitDataCodeEmail = new ButtonSubmitData(
                layoutBtnSubmitCodeEmail,
                context.getString(R.string.button_personPanelActivity_btnSubmitCode),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyForGetCodeClientEmail();
                    }
                });
    }



    @Override
    public void onAttach(IPersonPanelContract.PersonPanelView view) {
        _view = view;

        getInfoClient();
    }

    private void getInfoClient(){
        if (_view != null){
            _view.startLoadingInfoClient();
            setOnGetInfoClient(new OnGetInfoClient() {
                @Override
                public void onGetInfo(PersonInfo personInfo) {
                    _view.getInfoClient(personInfo.getClientName() , personInfo.getClientFamily());
                    checkStatusPhoneClient(personInfo.getClientPhone());
                    checkStatusEmailClient(personInfo.getClientEmail());
                    _view.endLoadingInfoClient();
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _view.endLoadingInfoClient();
                }
            });
        }
    }

    @Override
    public void setInfoClient(String clientName, String clientFamily){
        if (_view != null){
            _buttonSubmitDataClient.showProgress();

            setOnSetInfoClient(clientName, clientFamily, new OnSetInfoClient() {
                @Override
                public void onResult(String result) {
                    _buttonSubmitDataClient.showButton();
                    _popUpWindowMassage.showMassage(result);
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _buttonSubmitDataClient.showButton();
                }
            });
        }
    }





    private void checkStatusPhoneClient(String clientPhone){
        if (_view != null){
            if (clientPhone == null || clientPhone.equals("")){
                _view.showLayoutFormVerifyPhone();
            }
            else {
                _view.showLayoutSuccessVerifyPhone(clientPhone);
            }
        }
    }


    @Override
    public void setInputClientPhone(String clientPhone) {
        if (_view != null){
            _buttonSubmitDataPhone.showProgress();
            setOnSetClientPhone(clientPhone, new OnSetClientPhone() {
                @Override
                public void onGetSuccess() {
                    _buttonSubmitDataPhone.showButton();
                    _view.showLayoutFormCodeSubmitPhoneClient();
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _buttonSubmitDataPhone.showButton();
                }
            });
        }
    }


    @Override
    public void setCodeClientPhone(String codePhone) {
        if (_view != null){
            _buttonSubmitDataCodeEmail.showProgress();

            setOnSetClientPhoneCode(codePhone, new OnSetClientPhoneCode() {
                @Override
                public void onGetSuccess(String phone, String msg) {
                    _buttonSubmitDataCodeEmail.showButton();
                    _popUpWindowMassage.showMassage(msg);
                    backFromLayoutFormCodeSubmitPhoneClient();
                    _view.showLayoutSuccessVerifyPhone(phone);
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _buttonSubmitDataCodeEmail.showButton();
                }
            });
        }
    }

    @Override
    public void backFromLayoutFormCodeSubmitPhoneClient() {
        if (_view != null){
            //phone = "";
            //phoneToken = "";
            _view.showLayoutFormSubmitPhoneClient();
        }
    }





    private void checkStatusEmailClient(String clientEmail){
        if (_view != null){
            if (clientEmail == null || clientEmail.equals("")){
                _view.showLayoutFormVerifyEmail();
            }
            else {
                _view.showLayoutSuccessVerifyEmail(clientEmail);
            }
        }
    }

    @Override
    public void setInputClientEmail(String clientEmail) {
        if (_view != null){
            _buttonSubmitDataEmail.showProgress();

            setOnSetClientEmail(clientEmail, new OnSetClientEmail() {
                @Override
                public void onGetSuccess() {
                    _buttonSubmitDataEmail.showButton();
                    _view.showLayoutFormCodeSubmitEmailClient();
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _buttonSubmitDataEmail.showButton();
                }
            });
        }
    }

    @Override
    public void setCodeClientEmail(String codeEmail) {
        if (_view != null){
            _buttonSubmitDataCodeEmail.showProgress();

            setOnSetClientEmailCode(codeEmail, new OnSetClientEmailCode() {
                @Override
                public void onGetSuccess(String email, String msg) {
                    _buttonSubmitDataCodeEmail.showButton();
                    _view.showLayoutFormCodeSubmitEmailClient();
                    backFromLayoutFormCodeSubmitEmailClient();
                    _view.showLayoutSuccessVerifyEmail(email);
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _buttonSubmitDataCodeEmail.showButton();
                }
            });
        }
    }

    @Override
    public void backFromLayoutFormCodeSubmitEmailClient() {
        if (_view != null){
            //email = "";
            //emailToken = "";
            _view.showLayoutFormSubmitEmailClient();
        }
    }





    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
