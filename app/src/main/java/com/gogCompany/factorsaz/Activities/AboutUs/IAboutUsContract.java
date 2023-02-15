package com.gogCompany.factorsaz.Activities.AboutUs;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOnlineFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSocial;

public interface IAboutUsContract {

    interface AboutUsView extends BaseView {
        void getDataAboutUs(String appName , String aboutUs , String address , String phone , String email , String appVersion);
        void onGetListSocials(RecyclerViewItemSocial recyclerViewItemSocial , LinearLayoutManager linearLayoutManager);
    }

    interface AboutUsPresenter extends BasePresenter<IAboutUsContract.AboutUsView> {
        void goToHome();
    }
}
