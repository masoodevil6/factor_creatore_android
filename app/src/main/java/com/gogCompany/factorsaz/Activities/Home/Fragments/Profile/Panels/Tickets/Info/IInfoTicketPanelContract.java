package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Info;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemTicketAnswerClient;

public interface IInfoTicketPanelContract {

    interface InfoTicketPanelView extends BaseView {
        void onGetDataParentTicket(String titleTicket , String titleCategory , String dateTicket , boolean status , int textStatusColor , String titleStatusTicket , String textTicket);
        void onGetListAnswersTicket(RecyclerViewItemTicketAnswerClient recyclerViewItemTicketAnswerClient , LinearLayoutManager linearLayoutManager, boolean existAnswers);

    }

    interface InfoTicketPanelPresenter extends BasePresenter<IInfoTicketPanelContract.InfoTicketPanelView> {
        void goToHome();
        void goToAddTicket();
        void getDataInfoTicket();
    }

}
