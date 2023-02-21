package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Subscribe;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOnlineFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribeActive;

public interface ISubscribePanelContract {

    interface SubscribePanelView extends BaseView {
        void clientIsUnauthenticatedApp();
        void onGetListSubscribeActive(RecyclerViewItemSubscribeActive recyclerViewItemSubscribeActive , LinearLayoutManager linearLayoutManager, boolean existSubscribe);
    }

    interface SubscribePanelPresenter extends BasePresenter<ISubscribePanelContract.SubscribePanelView> {
        void gotoListSubscribesActivity();
    }
}
