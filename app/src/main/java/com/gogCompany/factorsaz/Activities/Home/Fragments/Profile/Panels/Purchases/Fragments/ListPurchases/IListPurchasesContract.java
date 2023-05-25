package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.ListPurchases;

import android.widget.ArrayAdapter;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders.IListOrderContract;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IListPurchasesContract {

    interface ListPurchasesPanelView extends BaseView {

        void clientIsUnauthenticatedApp(String errorMsg);
        void stateShowExistItemPurchase(boolean existItemOrder);
        void gotoInfoOrderSelected(String purchaseResNum);
        void startLoading();

    }

    interface ListPurchasePanelPresenter extends BasePresenter<ListPurchasesPanelView> {
        void setItemsSearcher(String purchaseResNum);
    }


}
