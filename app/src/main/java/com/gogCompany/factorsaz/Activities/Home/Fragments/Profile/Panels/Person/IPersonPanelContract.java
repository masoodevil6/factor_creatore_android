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


    }

    interface PersonPanelPresenter extends BasePresenter<IPersonPanelContract.PersonPanelView> {
        void setInfoClient(String clientName, String clientFamily);
    }

}
