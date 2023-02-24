package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribeActive;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemTicketClient;

public interface ITicketPanelContract {

    interface TicketPanelView extends BaseView {
        void clientIsUnauthenticatedApp();
        void onGetListTicket(RecyclerViewItemTicketClient recyclerViewItemTicketClient , LinearLayoutManager linearLayoutManager, boolean existTicket);

    }

    interface TicketPanelPresenter extends BasePresenter<ITicketPanelContract.TicketPanelView> {
        void gotoAddTicket();
    }

}
