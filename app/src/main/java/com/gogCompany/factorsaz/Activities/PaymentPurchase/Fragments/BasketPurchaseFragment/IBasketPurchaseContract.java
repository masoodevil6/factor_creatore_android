package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.BasketPurchaseFragment;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFormSelectedInSubscribe;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPayment;

public interface IBasketPurchaseContract {
    interface BasketPurchaseContractView extends BaseView {
        void loadingGetData();
        void finishLoadingData();
        void onGetRecyclerViewItemForms(RecyclerViewItemFormSelectedInSubscribe recyclerViewItemPayment , LinearLayoutManager linearLayoutManager , boolean existForm);

        String onGetInputCodeOff();
        void onGetResultCheckCodeOff(int backgroundColor , String title);

        void gotoLogin(String msg);
        void goToSubscribeActivityWithErrorReasonSubscribeActive();
        void goToPayment(String subscribeSlug , String codeOff);
    }

    interface BasketPurchaseContractPresenter extends BasePresenter<BasketPurchaseContractView> {

    }
}
