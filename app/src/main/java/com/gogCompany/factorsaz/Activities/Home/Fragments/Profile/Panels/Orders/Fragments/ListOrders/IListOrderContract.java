package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders;

import android.widget.ArrayAdapter;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IListOrderContract {

    interface ListOrderPanelView extends BaseView {
        void clientIsUnauthenticatedApp();
        void readyItemsSpinnerIsFinish(ArrayAdapter arrayAdapter);
        void stateShowExistItemOrder(boolean existItemOrder);
        void gotoInfoOrderSelected(String orderResNum);
        void startLoading();
    }

    interface ListOrderPanelPresenter extends BasePresenter<ListOrderPanelView> {
        void setItemsSearcher(String OrderResNum , String isFinish);
    }

}
