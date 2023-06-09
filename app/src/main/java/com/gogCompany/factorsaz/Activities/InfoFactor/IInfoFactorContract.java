package com.gogCompany.factorsaz.Activities.InfoFactor;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.widget.ArrayAdapter;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemProductsInFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemStores;

import Room.Models.UserStoreModel;

public interface IInfoFactorContract {

    interface InfoFactorView extends BaseView {

        void getDataItemTabInfoFactor(String tabName, int ColorItemNotSelected, int ColorItemSelected);


        void onGetInfoFactorSelected(String resNum , String customerName, String customerPhone , String customerAddress , String description);
        void onGetListStoreClient( ArrayAdapter<String> arrayAdapter);
        void onGetInfoStoreSelected(String storeName , String StorePhone , String StoreAddress);
        void onGetListProducts(boolean existProduct , RecyclerViewItemProductsInFactor recyclerViewItemProductsInFactor , LinearLayoutManager linearLayoutManager);
        void onGetTotalPriceProduct(String totalPrice);
        void onRequestFactorAndProducts();
    }

    interface InfoFactorPresenter extends BasePresenter<IInfoFactorContract.InfoFactorView> {
        void selectedTab(String tabName);


        void onGetTitleStoreSelected(String titleUnit);

        void onGoToAddStoreFroResult();
        void getResultInfoStoreActivity(int requestCode , int resultCode);

        void onGoToAddProductActivity();
        void getResultInfoProductActivity(int requestCode , int resultCode , Intent data);

        void onInsertFactorAndProducts(String storeName , String customerName , String customerPhone , String customerAddress , String description);

        void gotoExportFactorActivity();
        void goToHome();
    }

}
