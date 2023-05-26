package com.gogCompany.factorsaz.Activities.Product;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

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

    List<ProductUnitModel> _listUnits = new ArrayList<>();
    FactorProductModel _productModel = new FactorProductModel();
    long _productKey = -1;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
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
    }

    @Override
    public void onAttach(IProductContract.ProductView view) {
        _view = view;

        getListUnitsClient();

        if (_productKey > -1){
            _view.OnGetDefaultValueProduct(
                    _productModel.getFactorProductName() ,
                    _productModel.getFactorProductNum() ,
                    String.valueOf(_productModel.getFactorProductPrice())  ,
                    String.valueOf(_productModel.getFactorProductOff())
            );
        }

    }

    private void getListUnitsClient() {
        if (_view != null){
            setOnGetListUnitsClient(new OnGetListUnitsClient() {
                @Override
                public void onGetUnits(List<ProductUnitModel> listUnits) {
                    _listUnits = listUnits;
                    readyListUnits();
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                }
            });
        }
    }

    private void readyListUnits() {
        if (_view != null){
            List<String> listTitleUnit = new ArrayList<>();
            if (_productKey > -1){
                listTitleUnit.add(_productModel.getFactorProductUnit());
            }
            for (ProductUnitModel itemUnit: _listUnits ) {
                listTitleUnit.add(itemUnit.getProductUnitTitle());
            }

            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(_context , android.R.layout.simple_spinner_item , listTitleUnit);
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            _view.onGetListUnitClient(arrayAdapter);

            if (listTitleUnit.size() > 0){
                OnChangeTextUnitProduct(_productModel.getFactorProductNum() , listTitleUnit.get(0));
            }
        }
    }


    @Override
    public void onGoToAddUnitFroResult() {
        if (_view != null){
            _intentBetweenActivity.goToInfoUnitActivityForResult(0 , _activity);
        }
    }

    @Override
    public void getResultInfoUnitActivity(int requestCode, int resultCode) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_UNIT_ACTIVITY && resultCode == Activity.RESULT_OK){
                getListUnitsClient();
            }
        }
    }

    @Override
    public void OnChangeTextUnitProduct(double Num, String Unit) {
        if (_view != null){
            _view.OnGetTextNumAndUnit(Num +" " + Unit);
        }
    }

    @Override
    public void OnChangeTextNumOrOneOrOffOrTotalProduct(double Num, String Unit, long onePrice, long offPrice) {
        if (_view != null){
            OnChangeTextUnitProduct(Num , Unit);

            _view.OnGetTextOnePriceProduct(Helpers.numberFormat(onePrice));
            _view.OnGetTextOffPriceProduct(Helpers.numberFormat(offPrice));
            _view.OnGetTextTotalPriceProduct(Helpers.numberFormat((long) ((onePrice - offPrice)*Num)));
        }
    }

    @Override
    public void OnFinishAllDataProduct(String productName, double Num, String Unit, long onePrice, long offPrice) {
        if (_view != null){
            _productModel.setFactorProductName(productName);
            _productModel.setFactorProductNum(Num);
            _productModel.setFactorProductUnit(Unit);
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
