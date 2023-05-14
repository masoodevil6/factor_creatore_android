package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.PaymentPurchaseFragment;


import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

import ir.cafebazaar.poolakey.entity.PurchaseInfo;

public interface IPaymentPurchaseContract {

    interface PaymentPurchaseContractView extends BaseView {
        void showLoadingText();
        void hideLoadingText();
        void gotoLogin(String msg);
        void cancelPayment();

        void competePurchase(PurchaseInfo purchaseInfo);
    }

    interface PaymentPurchaseContractPresenter extends BasePresenter<PaymentPurchaseContractView> {

    }

}
