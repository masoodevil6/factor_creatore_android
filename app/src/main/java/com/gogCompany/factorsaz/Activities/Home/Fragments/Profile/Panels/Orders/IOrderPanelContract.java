package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages.IMessagesPanelContract;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IOrderPanelContract {

    interface OrderPanelView extends BaseView {
        void clientIsUnauthenticatedApp();
    }

    interface OrderPanelPresenter extends BasePresenter<OrderPanelView> {

    }

}
