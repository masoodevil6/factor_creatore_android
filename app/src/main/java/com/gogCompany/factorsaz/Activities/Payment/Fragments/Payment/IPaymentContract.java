package com.gogCompany.factorsaz.Activities.Payment.Fragments.Payment;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPayment;

public interface IPaymentContract {


    interface PaymentContractView extends BaseView {
        void loadingGetData();
        void finishLoadingData();
        void onGetListPayment(RecyclerViewItemPayment recyclerViewItemPayment ,  LinearLayoutManager linearLayoutManager , boolean existPayment);
        void onGetInfoPrice(String realPrice , String offPrice , String totalPrice);

        String onGetInputCodeOff();
        void onGetResultCheckCodeOff(int backgroundColor , String title);
        void goToUrlRequestPayment(String urlRequest);
    }

    interface PaymentContractPresenter extends BasePresenter<PaymentContractView> {

    }
}
