package com.gogCompany.factorsaz.Activities.Product;

import android.widget.ArrayAdapter;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IProductContract {
    interface ProductView extends BaseView {
        void onGetListUnitClient( ArrayAdapter<String> arrayAdapter);

        void OnGetDefaultValueProduct(String productName , double Num  , String onePrice , String offPrice);
        void OnGetTextNumAndUnit(String result);
        void OnGetTextOnePriceProduct(String result);
        void OnGetTextOffPriceProduct(String result);
        void OnGetTextTotalPriceProduct(String result);

        void OnRequestFinishDataProduct();
    }

    interface ProductPresenter extends BasePresenter<IProductContract.ProductView> {
        void onGoToAddUnitFroResult();
        void getResultInfoUnitActivity(int requestCode , int resultCode);

        void OnChangeTextUnitProduct(double Num , String Unit);
        void OnChangeTextNumOrOneOrOffOrTotalProduct(double Num , String Unit , long onePrice , long offPrice);

        void OnFinishAllDataProduct(String productName , double Num , String Unit , long onePrice , long offPrice);
        void goToHome();
    }
}
