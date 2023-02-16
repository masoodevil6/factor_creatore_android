package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFromSelected;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOfflineFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemStores;

public interface IOfflineFactorsContract {

    interface OfflineFactorView extends BaseView {
        void loadingGetData();
        void finishLoadingData();
        void onGetListOfflineFactors(RecyclerViewItemOfflineFactor recyclerViewItemOfflineFactor , LinearLayoutManager linearLayoutManager , boolean existFactor);

        void hideFormSelected();
        void showFormSelected();
        void onGetListFormsSelected(RecyclerViewItemFromSelected recyclerViewItemFromSelected, LinearLayoutManager linearLayoutManager);

        void getErrorAndGoToLoginFragment(String msgError);
    }

    interface OfflineFactorPresenter extends BasePresenter<IOfflineFactorsContract.OfflineFactorView> {
        void getOfflineFactor(String resNum);
    }
}
