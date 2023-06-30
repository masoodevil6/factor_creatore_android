package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.InfoPurchase;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemBasket;

public interface IInfoPurchaseContract {

    interface InfoPurchasePanelView extends BaseView {
        void startLoading();
        void endLoading();
        void clientIsUnauthenticatedApp(String errorMsg);
        void notExistPurchaseSelected();
        void onGetListBasket(RecyclerViewItemBasket recyclerViewItemBasket , LinearLayoutManager linearLayoutManager);
    }

    interface InfoPurchasePanelPresenter extends BasePresenter<InfoPurchasePanelView> {

    }

}
