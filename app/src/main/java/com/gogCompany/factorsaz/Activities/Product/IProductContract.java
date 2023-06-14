package com.gogCompany.factorsaz.Activities.Product;

import android.content.Intent;
import android.widget.ArrayAdapter;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSelectStore;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSelectUnit;

public interface IProductContract {
    interface ProductView extends BaseView {
        void onGetListUnitClient(RecyclerViewItemSelectUnit recyclerViewItemSelectUnit , LinearLayoutManager linearLayoutManager);

        void OnGetDefaultValueProduct(String productName , double Num  , String onePrice , String offPrice);
        void OnGetTextNumAndUnit(String result);

        Double OnGetNumProduct();

        void OnGetTextOnePriceProduct(String result);
        void OnGetTextOffPriceProduct(String result);
        void OnGetTextTotalPriceProduct(String result);

        void OnRequestFinishDataProduct();

    }

    interface ProductPresenter extends BasePresenter<IProductContract.ProductView> {
        void onGoToAddUnitFroResult(long unitId);
        void getResultInfoUnitActivity(int requestCode , int resultCode ,@Nullable Intent data);

        void OnChangeTextUnitProduct(double Num);
        void OnChangeTextNumOrOneOrOffOrTotalProduct(double Num , long onePrice , long offPrice);

        void OnFinishAllDataProduct(String productName , double Num  , long onePrice , long offPrice);
        void goToHome();
    }
}
