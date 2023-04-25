package com.gogCompany.factorsaz.Activities.Payment.Fragments.Result;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IResultContract {

    interface ResultContractView extends BaseView {
        void loadingGetData();
        void finishLoadingData();
        void onGetErrorNotExistPayment();
        void onGoToInfoOrder(String orderResNum);
        void stateShowBtnInfoOder(boolean statusPayment);
    }

    interface ResultContractPresenter extends BasePresenter<ResultContractView> {
        void goToInfoOrder();
    }

}
