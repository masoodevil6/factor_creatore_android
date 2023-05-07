package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Login.Register;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

import Retrofit.Models.Login.RegisterEmailOrPhoneClientModel;

public interface IRegisterLoginContract {

    interface RegisterLoginView extends BaseView {
        void onClickSubmitData();
        void onFinishRequestRegisterClient(RegisterEmailOrPhoneClientModel token);
    }

    interface RegisterLoginPresenter extends BasePresenter<IRegisterLoginContract.RegisterLoginView> {
        void submitEmailOrPhoneClient(String emailOrPhone);
        void gotoRulesActivity();
    }

}
