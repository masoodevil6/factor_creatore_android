package com.gogCompany.factorsaz.Activities.AboutUs;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemSocial;

public interface IAboutUsContract {

    interface AboutUsView extends BaseView {
        void startLoadingAboutUs();
        void finishLoadingAboutUs();
        void getDataAboutUs(String appName , String aboutUs , String address , String phone , String email , String appVersion);
        void onGetListSocials(RecyclerViewItemSocial recyclerViewItemSocial , LinearLayoutManager linearLayoutManager);
    }

    interface AboutUsPresenter extends BasePresenter<IAboutUsContract.AboutUsView> {
        void goToHome();
    }
}
