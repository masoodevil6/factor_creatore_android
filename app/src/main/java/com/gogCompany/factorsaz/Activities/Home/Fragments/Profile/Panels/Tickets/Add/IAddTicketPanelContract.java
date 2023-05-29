package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Add;

import android.widget.ArrayAdapter;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IAddTicketPanelContract {

    interface AddTicketPanelView extends BaseView {

        void onHideFormSendTicket();
        void getFullNameClient(String fullName);
        void onShowFormSendTicket();

        void readyForSendFormTicket();
        void goToBackActivity();
        void getDataFormTicket(String titleTicket , ArrayAdapter<String> arrayAdapter , int categorySelected);
    }

    interface AddTicketPanelPresenter extends BasePresenter<IAddTicketPanelContract.AddTicketPanelView> {
        void goToHome();
        void sendFormTicket(String titleCategory  ,  String titleTicket , String textTicket );
    }

}
