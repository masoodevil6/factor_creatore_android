package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IProfileContract {

    interface ProfileView extends BaseView {


        void loginSuccessClient();
    }

    interface ProfilePresenter extends BasePresenter<IProfileContract.ProfileView> {
        void checkAttachFragment(String  textErrorMsg);
        void resetLoginFragment(String textErrorMsg);


    }

}
