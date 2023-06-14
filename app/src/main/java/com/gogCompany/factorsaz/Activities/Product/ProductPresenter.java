package com.gogCompany.factorsaz.Activities.Product;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitModel;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSelectUnit;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Public.Variables;
import Room.Models.FactorProductModel;
import Room.Models.ProductUnitModel;

public class ProductPresenter extends ProductModel implements IProductContract.ProductPresenter{

    ButtonSubmitData _buttonSubmitData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    DialogConfirmDelete _dialogConfirmDelete;


    List<ProductUnitModel> _listUnits = new ArrayList<>();
    FactorProductModel _productModel = new FactorProductModel();
    long _productKey = -1;
    String _unitSelected = "";

    Context _context;
    Activity _activity;
    public ProductPresenter(Context context , Activity activity, View btnAddProduct ,FactorProductModel productModel ,long productKey ) {
        super(context);
        _activity = activity;
        _context = context;
        _productModel = productModel;
        _productKey = productKey;

        _buttonSubmitData = new ButtonSubmitData(
                btnAddProduct,
                context.getString(R.string.button_productActivity_btnAddFactor),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.OnRequestFinishDataProduct();
                    }
                });
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _dialogConfirmDelete = new DialogConfirmDelete(context);
    }

    @Override
    public void onAttach(IProductContract.ProductView view) {
        _view = view;

        getListUnitsClient(0);

        if (_productKey > -1){
            _view.OnGetDefaultValueProduct(
                    _productModel.getFactorProductName() ,
                    _productModel.getFactorProductNum() ,
                    String.valueOf(_productModel.getFactorProductPrice())  ,
                    String.valueOf(_productModel.getFactorProductOff())
            );
        }

    }

    private void getListUnitsClient(long unitId) {
        if (_view != null){
            setOnGetListUnitsClient(new OnGetListUnitsClient() {
                @Override
                public void onGetUnits(List<ProductUnitModel> listUnits) {
                    _listUnits = listUnits;
                    readyListUnits(unitId);
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                }
            });
        }
    }

    private void readyListUnits(long unitId) {
        if (_view != null){

            if (unitId == 0 && _productKey > -1){
                _unitSelected = _productModel.getFactorProductUnit();
            }
            else if (unitId > 0){
                for (ProductUnitModel productUnitModel: _listUnits) {
                    if (productUnitModel.getProductUnitId() == unitId){
                        _unitSelected = productUnitModel.getProductUnitTitle();
                        break;
                    }
                }
            }
            OnChangeTextUnitProduct(_productModel.getFactorProductNum());


            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.HORIZONTAL , false);
            RecyclerViewItemSelectUnit recyclerViewItemSelectUnit = new RecyclerViewItemSelectUnit(
                    _context, _unitSelected , _listUnits,
                    new RecyclerViewItemSelectUnit.OnClickItemSelectUnit() {
                        @Override
                        public void onSelectProductUnit(String productUnit) {
                            _unitSelected = productUnit;
                            OnChangeTextUnitProduct(_view.OnGetNumProduct());
                        }

                        @Override
                        public void onEditProductUnit(long unitId) {
                            onGoToAddUnitFroResult(unitId);
                        }

                        @Override
                        public void onDeleteProductUnit(long unitId , long productUnitSelected) {
                            deleteProductUnitClient(unitId , productUnitSelected );
                        }
                    });
            _view.onGetListUnitClient(recyclerViewItemSelectUnit , linearLayoutManager);
        }
    }

    private void deleteProductUnitClient(long unitId , long productUnitSelected){
        if (_view != null){
            _dialogConfirmDelete.show(new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                @Override
                public void doDelete() {
                    _dialogConfirmDelete.ShowLoadingDialog();
                    setOnDeleteProductUnitClient(unitId, new OnDeleteProductUnitClient() {
                        @Override
                        public void onSuccess() {
                            _dialogConfirmDelete.ShowButtonDialog();
                            _dialogConfirmDelete.DismisDialog();
                            getListUnitsClient(productUnitSelected);
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _dialogConfirmDelete.ShowButtonDialog();
                        }
                    });
                }
            });
        }
    }



    @Override
    public void onGoToAddUnitFroResult(long unitId) {
        if (_view != null){
            _intentBetweenActivity.goToInfoUnitActivityForResult(unitId , _activity);
        }
    }

    @Override
    public void getResultInfoUnitActivity(int requestCode, int resultCode ,@Nullable Intent data) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_UNIT_ACTIVITY && resultCode == Activity.RESULT_OK){

                long newUnitId = 0;
                assert data != null;
                Bundle extras = data.getExtras();
                if (extras != null){
                    if (extras.containsKey("unitId")){
                        newUnitId = extras.getLong("unitId" , 0);
                    }
                }
                getListUnitsClient(newUnitId);

            }
        }
    }

    @Override
    public void OnChangeTextUnitProduct(double Num) {
        if (_view != null){
            _view.OnGetTextNumAndUnit(Num +" " + _unitSelected);
        }
    }

    @Override
    public void OnChangeTextNumOrOneOrOffOrTotalProduct(double Num, long onePrice, long offPrice) {
        if (_view != null){
            OnChangeTextUnitProduct(Num);

            _view.OnGetTextOnePriceProduct(Helpers.numberFormat(onePrice));
            _view.OnGetTextOffPriceProduct(Helpers.numberFormat(offPrice));
            _view.OnGetTextTotalPriceProduct(Helpers.numberFormat((long) ((onePrice - offPrice)*Num)));
        }
    }

    @Override
    public void OnFinishAllDataProduct(String productName, double Num, long onePrice, long offPrice) {
        if (_view != null){
            _productModel.setFactorProductName(productName);
            _productModel.setFactorProductNum(Num);
            _productModel.setFactorProductUnit(_unitSelected);
            _productModel.setFactorProductPrice(onePrice);
            _productModel.setFactorProductOff(offPrice);

            _intentBetweenActivity.goBackInfoFactorFromProductActivityForResultSuccess(_productModel , _productKey , _activity);
        }
    }

    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
