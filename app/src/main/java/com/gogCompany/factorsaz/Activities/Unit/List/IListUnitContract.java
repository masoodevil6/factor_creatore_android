package com.gogCompany.factorsaz.Activities.Unit.List;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading.RecyclerViewItemUnits;

public interface IListUnitContract {

    interface ListUnitView extends BaseView {
        void onGetListUnits(RecyclerViewItemUnits recyclerViewItemUnits ,  LinearLayoutManager linearLayoutManager);
    }

    interface ListUnitPresenter extends BasePresenter<IListUnitContract.ListUnitView> {
        void goToInfoUnit();
        void getResultInfoUnitActivity(int requestCode , int resultCode);
        void goToHome();
    }


}
