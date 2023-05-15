package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IPurchasePanelContract {

    interface PurchasePanelView extends BaseView {
        void clientIsUnauthenticatedApp();
    }

    interface PurchasePanelPresenter extends BasePresenter<PurchasePanelView> {

    }

}
