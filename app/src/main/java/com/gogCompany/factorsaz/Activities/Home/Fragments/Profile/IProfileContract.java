package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IProfileContract {

    interface ProfileView extends BaseView {
        void clientIsUnauthenticatedApp();

        void goToImageFragment();
        void goToFactorsFragment();
        void goToStoresFragment();
        void logoutFromPanel();

        void loginSuccessClient();

        void gotoPanelSelectedInClientFragment();
    }

    interface ProfilePresenter extends BasePresenter<IProfileContract.ProfileView> {
        void checkAttachFragment(String  textErrorMsg);
        void resetLoginFragment(String textErrorMsg);
        void gotoFragmentPanelSelected(String panelName);

        void resetClientPanelsToMainPanel();
    }

}
