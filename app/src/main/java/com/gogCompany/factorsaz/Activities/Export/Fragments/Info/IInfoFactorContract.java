package com.gogCompany.factorsaz.Activities.Export.Fragments.Info;

import android.net.Uri;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemProductsInfoFactor;

public interface IInfoFactorContract {

    interface InfoFactorView extends BaseView {
        void loadingGetData();
        void finishLoadingData();

        void showImageLogo(Uri logo);
        void onGetErrorFactor(String msgError);
        void onGetDataInfoFactor(String resNum , String dateCreated ,
                                 String storeName , String storePhone, String storeAddress ,
                                 String customerName, String customerPhone,String customerAddress ,
                                 String description  , String totalPrice);
        void onGetListProductsFactor(RecyclerViewItemProductsInfoFactor recyclerViewItemProductsInfoFactor , LinearLayoutManager linearLayoutManager);
    }

    interface InfoFactorPresenter extends BasePresenter<IInfoFactorContract.InfoFactorView> {

    }

}
