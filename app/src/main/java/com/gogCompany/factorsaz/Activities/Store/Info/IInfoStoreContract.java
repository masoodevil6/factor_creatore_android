package com.gogCompany.factorsaz.Activities.Store.Info;

import com.gogCompany.factorsaz.Activities.Unit.Info.IInfoUnitContract;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IInfoStoreContract {

    interface InfoStoreView extends BaseView {
        void onGetInfoStoreSelected(String storeName, String storePhone ,String storeAddress);
        void onClickSubmitDataStore();
    }

    interface InfoStorePresenter extends BasePresenter<IInfoStoreContract.InfoStoreView> {
        void submitInfoStore(String storeName, String storePhone ,String storeAddress);
        void goToHome();
    }

}
