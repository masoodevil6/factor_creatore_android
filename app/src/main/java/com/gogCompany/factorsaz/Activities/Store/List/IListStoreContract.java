package com.gogCompany.factorsaz.Activities.Store.List;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemStores;

public interface IListStoreContract {

    interface ListStoreView extends BaseView {
        void onGetListStores(RecyclerViewItemStores recyclerViewItemUnits , LinearLayoutManager linearLayoutManager);
    }

    interface ListStorePresenter extends BasePresenter<IListStoreContract.ListStoreView> {
        void goToInfoStore();
        void goToHome();
        void getResultInfoStoreActivity(int requestCode , int resultCode);
    }

}
