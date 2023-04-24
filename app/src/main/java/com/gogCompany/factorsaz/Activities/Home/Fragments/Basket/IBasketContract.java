package com.gogCompany.factorsaz.Activities.Home.Fragments.Basket;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemBasket;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOnlineFactor;

public interface IBasketContract {

    interface BasketContractView extends BaseView {
        void loadingGetData();

        void finishLoadingData();

        void onGetListBasket(RecyclerViewItemBasket recyclerViewItemBasket , LinearLayoutManager linearLayoutManager, boolean existBasket);

        void onGetInfoPrice(String realPrice , String offPrice , String totalPrice);

        void clientNotLogin(String msg);
    }

    interface BasketContractPresenter extends BasePresenter<BasketContractView> {
        void GoToListSubscribeLayout();
        void getListBasketClient();

    }

}
