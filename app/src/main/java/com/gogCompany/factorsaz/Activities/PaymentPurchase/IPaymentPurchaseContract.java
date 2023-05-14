package com.gogCompany.factorsaz.Activities.PaymentPurchase;

import androidx.activity.result.ActivityResultRegistry;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IPaymentPurchaseContract {
    interface PaymentPurchaseContractView extends BaseView {
        void getDataStepFragment(int step , int ColorWhite, int ColorItemNotSelected, int ColorItemSelected);
        void goToBack();

        ActivityResultRegistry getActivityResultRegistryForPaymentPurchase();
    }

    interface PaymentPurchaseContractPresenter extends BasePresenter<PaymentPurchaseContractView> {
        void goToHome();
    }
}
