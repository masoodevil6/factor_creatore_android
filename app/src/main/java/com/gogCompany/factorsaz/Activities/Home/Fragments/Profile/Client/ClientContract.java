package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface ClientContract {

    interface ClientView extends BaseView {
        void getUserEmail(String userEmail);
    }

    interface ClientPresenter extends BasePresenter<ClientContract.ClientView> {
        void goToPanelClient(String panelName);
    }

}
