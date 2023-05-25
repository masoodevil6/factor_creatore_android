package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.content.Intent;

import androidx.annotation.Nullable;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IProfileContract {

    interface ProfileView extends BaseView {
        void clientIsUnauthenticatedApp();

        void goToCommentPanelActivity();
        void goToMessagePanelActivity();
        void goToPersonPanelActivity();
        void goToPurchasePanelActivity();
        void goToSubscribePanelActivity();
        void goToTicketPanelActivity();


        void goToImageFragment();
        void goToFactorsFragment();
        void goToUnitFragment();
        void goToStoresFragment();
        void logoutFromPanel();

        void goToListSubscribe();
        void goToAboutUs();
        void goToRules();
        void goToSite();

        void loginSuccessClient();

    }

    interface ProfilePresenter extends BasePresenter<IProfileContract.ProfileView> {
        void checkAttachFragment(String  textErrorMsg);
        void resetLoginFragment(String textErrorMsg);
        void gotoFragmentPanelSelected(String panelName);

        void resetClientPanelsToMainPanel();

        void getOnActivityResultSmsReceiver(int requestCode, int resultCode, @Nullable Intent data);
    }

}
