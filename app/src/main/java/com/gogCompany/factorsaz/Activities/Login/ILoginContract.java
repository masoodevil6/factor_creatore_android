package com.gogCompany.factorsaz.Activities.Login;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface ILoginContract {

    interface LoginView extends BaseView {

    }

    interface LoginPresenter extends BasePresenter<ILoginContract.LoginView> {

    }

}
