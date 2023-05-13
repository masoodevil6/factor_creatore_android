package com.gogCompany.factorsaz.Activities.PaymentPurchase;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IPaymentPurchaseContract {
    interface PaymentPurchaseContractView extends BaseView {
        void getDataStepFragment(int step , int ColorWhite, int ColorItemNotSelected, int ColorItemSelected);
        void goToBack();
    }

    interface PaymentPurchaseContractPresenter extends BasePresenter<PaymentPurchaseContractView> {
        void goToHome();
    }
}
