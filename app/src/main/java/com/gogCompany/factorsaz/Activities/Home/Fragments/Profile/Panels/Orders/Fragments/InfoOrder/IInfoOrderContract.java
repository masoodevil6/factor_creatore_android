package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemBasket;

public interface IInfoOrderContract {

    interface InfoOrderPanelView extends BaseView {
        void startLoading();
        void endLoading();
        void clientIsUnauthenticatedApp();
        void notExistOrderSelected();
        void onGetListBasket(RecyclerViewItemBasket recyclerViewItemBasket , LinearLayoutManager linearLayoutManager);
    }

    interface InfoOrderPanelPresenter extends BasePresenter<InfoOrderPanelView> {

    }

}
