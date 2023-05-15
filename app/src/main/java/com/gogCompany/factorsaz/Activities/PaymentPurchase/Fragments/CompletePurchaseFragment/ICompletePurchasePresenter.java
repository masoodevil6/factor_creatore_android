package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface ICompletePurchasePresenter {
    interface CompletePurchaseContractView extends BaseView {
        void loadingGetData();
        void finishLoadingData();
        void onGetErrorNotExistPayment();
        void onGoToInfoOrder(String orderResNum);
        void stateShowBtnInfoOder(boolean statusPayment);
        void gotoLogin(String msg);
    }

    interface CompletePurchaseContractPresenter extends BasePresenter<CompletePurchaseContractView> {
        void goToInfoOrder();
    }
}
