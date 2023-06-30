package com.gogCompany.factorsaz.Activities.Home.Fragments.Basket;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemBasket;

public interface IBasketContract {

    interface BasketContractView extends BaseView {
        void loadingGetData();

        void finishLoadingData();

        void onGetListBasket(RecyclerViewItemBasket recyclerViewItemBasket , LinearLayoutManager linearLayoutManager, boolean existBasket);

        void clientNotLogin(String msg);
    }

    interface BasketContractPresenter extends BasePresenter<BasketContractView> {
        void GoToListSubscribeLayout();
        void getListBasketClient();

    }

}
