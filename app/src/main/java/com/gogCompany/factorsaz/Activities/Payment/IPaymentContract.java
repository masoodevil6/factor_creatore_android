package com.gogCompany.factorsaz.Activities.Payment;

import com.gogCompany.factorsaz.Activities.Home.IHomeContract;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IPaymentContract {

    interface PaymentContractView extends BaseView {

        void getDataStepFragment(int step , int ColorWhite, int ColorItemNotSelected, int ColorItemSelected);

    }

    interface PaymentContractPresenter extends BasePresenter<PaymentContractView> {

        void goToHome();

    }

}
