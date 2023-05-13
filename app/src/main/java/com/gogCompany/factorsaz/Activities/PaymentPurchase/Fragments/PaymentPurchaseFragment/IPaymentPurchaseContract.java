package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.PaymentPurchaseFragment;


import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IPaymentPurchaseContract {

    interface PaymentPurchaseContractView extends BaseView {
        void showLoadingText();
        void hideLoadingText();

        void gotoLogin(String msg);
    }

    interface PaymentPurchaseContractPresenter extends BasePresenter<PaymentPurchaseContractView> {

    }

}
