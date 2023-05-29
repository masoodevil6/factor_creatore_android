package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOfflineFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOnlineFactor;

public interface IOnlineFactorsContract {

    interface OnlineFactorView extends BaseView {
        void loadingGetData();
        void finishLoadingData();
        void onGetListOnlineFactors(RecyclerViewItemOnlineFactor recyclerViewItemOnlineFactor , LinearLayoutManager linearLayoutManager, boolean existFactor);
        void onGetImageCodeOffPublic(String image);
        void clientIsUnauthenticatedApp();
    }

    interface OnlineFactorPresenter extends BasePresenter<IOnlineFactorsContract.OnlineFactorView> {
        void getOnlineFactor(String resNum);
        void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults);

        boolean checkLoginClient();
    }

}
