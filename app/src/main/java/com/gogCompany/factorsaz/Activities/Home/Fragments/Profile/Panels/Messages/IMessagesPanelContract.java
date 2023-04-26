package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IMessagesPanelContract {

    interface MessagesPanelView extends BaseView {
        void showNotExistComment();
        void showListComments();
        void  clientIsUnauthenticatedApp();
    }

    interface MessagesPanelPresenter extends BasePresenter<MessagesPanelView> {

    }

}
