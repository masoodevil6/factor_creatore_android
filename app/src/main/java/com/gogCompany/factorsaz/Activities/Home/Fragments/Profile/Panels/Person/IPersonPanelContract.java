package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IPersonPanelContract {

    interface PersonPanelView extends BaseView {
        void clientIsUnauthenticatedApp();

        void startLoadingInfoClient();
        void endLoadingInfoClient();

        void getInfoClient(String clientName, String clientFamily);
        void readyForGetInfoClient();

        void showLayoutFormVerifyPhone();
        void showLayoutFormSubmitPhoneClient();
        void readyForGetInputClientPhone();
        void showLayoutFormCodeSubmitPhoneClient();
        void readyForGetCodeClientPhone();
        void showLayoutSuccessVerifyPhone(String Phone);

        void showLayoutFormVerifyEmail();
        void showLayoutFormSubmitEmailClient();
        void readyForGetInputClientEmail();
        void showLayoutFormCodeSubmitEmailClient();
        void readyForGetCodeClientEmail();
        void showLayoutSuccessVerifyEmail(String email);
    }

    interface PersonPanelPresenter extends BasePresenter<IPersonPanelContract.PersonPanelView> {
        void setInfoClient(String clientName, String clientFamily);

        void setInputClientPhone(String clientPhone);
        void setCodeClientPhone(String codePhone);
        void backFromLayoutFormCodeSubmitPhoneClient();

        void setInputClientEmail(String clientEmail);
        void setCodeClientEmail(String codeEmail);
        void backFromLayoutFormCodeSubmitEmailClient();
    }

}
