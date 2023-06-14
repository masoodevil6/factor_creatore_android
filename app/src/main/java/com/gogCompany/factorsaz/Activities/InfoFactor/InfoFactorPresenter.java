package com.gogCompany.factorsaz.Activities.InfoFactor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Activities.Product.ProductModel;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemProductsInFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSelectStore;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Public.Variables;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.UserStoreModel;

public class InfoFactorPresenter extends InfoFactorModel implements IInfoFactorContract.InfoFactorPresenter {


    ButtonSubmitData _buttonSubmitData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    DialogConfirmDelete _dialogConfirmDelete;

    List<UserStoreModel> _listStores = new ArrayList<>();
    UserStoreModel _userStoreSelected = new UserStoreModel();
    List<FactorProductModel> _listProducts = new ArrayList<>();
    FactorModel _factor = new FactorModel();

    Drawable _iconClose ,  _iconOpen;
    boolean _isOpenStore = false;
    boolean _isOpenCustomer = false;
    boolean _isOpenDescription = false;
    boolean _isOpenProducts = true;

    Context _context;
    Activity _activity;
    long _factorId =0;
    long _formId =0;

    public InfoFactorPresenter(Context context , Activity activity, long factorId , long formId, View btnAddFactor) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;
        _formId = formId;

        _iconClose = AppCompatResources.getDrawable(_context, R.drawable.drawable_icon_arrow_close_white);
        _iconClose = AppCompatResources.getDrawable(_context, R.drawable.icon_arrow_open_white);

        _buttonSubmitData = new ButtonSubmitData(
                btnAddFactor,
                context.getString(R.string.button_infoFactorActivity_btnAddFactor),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.onRequestFactorAndProducts();
                    }
                });

        _dialogConfirmDelete = new DialogConfirmDelete(context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IInfoFactorContract.InfoFactorView view) {
        _view = view;

        if (_factorId > 0){
            getInfoFactorAndProduct();
        }

        getListStoresClient(_factor.getFactorStoreId());
    }

    ////==============================================
    //// open/close tabs
    ////==============================================


    @Override
    public void selectedTab(String tabName) {
        if (_view != null){
            int grey = _context.getResources().getColor(R.color.white);
            int blue = _context.getResources().getColor(R.color.SecondaryColor);

            _view.getDataItemTabInfoFactor(tabName , grey , blue);
        }
    }








    ////==============================================
    //// info factor and products
    ////==============================================
    private void getInfoFactorAndProduct() {
        if (_view != null){
            setOnGetFactorAndProductsClient(_factorId, new OnGetFactorAndProductsClient() {
                @Override
                public void onGetFactorAndProduct(FactorModel factor, List<FactorProductModel> products) {
                    _factor = factor;
                    _view.onGetInfoFactorSelected(
                            factor.getFactorResNum() ,
                            factor.getFactorCustomerName() ,
                            factor.getFactorCustomerPhone() ,
                            factor.getFactorCustomerAddress() ,
                            factor.getFactorDescription()
                    );
                    _listProducts = products;
                    readyRecyclerViewProduct();
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                }
            });
        }
    }


    ////==============================================
    //// stores
    ////==============================================
    private void getListStoresClient(long storeId) {
        if (_view != null){
            setOnGetListStoresClient(new OnGetListStoresClient() {
                @Override
                public void onGetStores(List<UserStoreModel> listStores) {
                    for (UserStoreModel itemStore: listStores ) {
                        if (itemStore.getStoreId() == storeId){
                            _userStoreSelected = itemStore;
                            _view.onGetInfoStoreSelected(_userStoreSelected.getStoreName() , _userStoreSelected.getStorePhone() , _userStoreSelected.getStoreAddress());
                            break;
                        }
                    }
                    readyListStores(_userStoreSelected , listStores);
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                }
            });
        }
    }

    private void readyListStores(UserStoreModel storeDefaultModel , List<UserStoreModel> listStores){
        if (_view != null){
            GridLayoutManager gridLayoutManager = new GridLayoutManager(_context, 2 , GridLayoutManager.HORIZONTAL , false);
            RecyclerViewItemSelectStore recyclerViewItemSelectStore = new RecyclerViewItemSelectStore(
                    _context, storeDefaultModel, listStores,
                    new RecyclerViewItemSelectStore.OnClickItemSelectStore() {
                        @Override
                        public void onSelectFormCategory(UserStoreModel storeModel) {
                            _userStoreSelected = storeModel;
                            _view.onGetInfoStoreSelected(storeModel.getStoreName() , storeModel.getStorePhone() , storeModel.getStoreAddress());
                        }

                        @Override
                        public void onEditStore(long storeId) {
                            onGoToAddStoreFroResult(storeId);
                        }

                        @Override
                        public void onDeleteStore(long storeId, long storeIdSelected) {
                            deleteProductStoreClient(storeId , storeIdSelected );
                        }
                    });
            _view.onGetListStoreClient(recyclerViewItemSelectStore , gridLayoutManager);
        }
    }

    private void deleteProductStoreClient(long storeId , long storeIdSelected){
        if (_view != null){
            _dialogConfirmDelete.show(new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                @Override
                public void doDelete() {
                    _dialogConfirmDelete.ShowLoadingDialog();

                    setOnDeleteStoreClient(storeId, new OnDeleteStoreClient() {
                        @Override
                        public void onSuccess() {
                            _dialogConfirmDelete.ShowButtonDialog();
                            _dialogConfirmDelete.DismisDialog();
                            getListStoresClient(storeIdSelected);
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
    public void onGoToAddStoreFroResult(long storeId) {
        if (_view != null){
            _intentBetweenActivity.goToInfoStoreActivityForResult(storeId , _activity);
        }
    }

    @Override
    public void getResultInfoStoreActivity(int requestCode, int resultCode ,  @Nullable Intent data) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_STORE_ACTIVITY && resultCode == Activity.RESULT_OK){

                long newStoreId = 0;
                assert data != null;
                Bundle extras = data.getExtras();
                if (extras != null){
                    if (extras.containsKey("storeId")){
                        newStoreId = extras.getLong("storeId" , 0);
                    }
                }
                getListStoresClient(newStoreId);
            }
        }
    }


    ////==============================================
    //// products
    ////==============================================

    @Override
    public void onGoToAddProductActivity() {
        if (_view != null){
            _intentBetweenActivity.goToProductActivityForResult(new FactorProductModel() , -1 , _activity);
        }
    }


    @Override
    public void getResultInfoProductActivity(int requestCode, int resultCode, Intent data) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_PRODUCT_ACTIVITY && resultCode == Activity.RESULT_OK && data != null){
                FactorProductModel productModel = (FactorProductModel) data.getSerializableExtra("productModel");
                long productKey = data.getExtras().getLong("productKey" , 0);

                if (productKey > -1){
                    _listProducts.set((int) productKey, productModel);
                }
                else {
                    _listProducts.add(productModel);
                }
            }
            readyRecyclerViewProduct();
        }
    }


    private void readyRecyclerViewProduct(){
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemProductsInFactor recyclerViewItemProductsInFactor =
                    new RecyclerViewItemProductsInFactor(_context, _listProducts, new RecyclerViewItemProductsInFactor.OnClickItemProduct() {
                        @Override
                        public void onClickEditIcon(FactorProductModel productModel ,int position) {
                            _intentBetweenActivity.goToProductActivityForResult(productModel, position , _activity);
                        }

                        @Override
                        public void onClickDeleteIcon(FactorProductModel productModel  ,int position) {
                            _dialogConfirmDelete.show(
                                    new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                                        @Override
                                        public void doDelete() {
                                            _listProducts.remove(productModel);
                                            _dialogConfirmDelete.DismisDialog();
                                            readyRecyclerViewProduct();
                                        }
                                    });
                        }

                        @Override
                        public void onGetTotalPrice(long totalPrice) {
                            _view.onGetTotalPriceProduct(Helpers.numberFormat(totalPrice));
                        }
                    });

            boolean existProducts = false;
            if (_listProducts.size() > 0){
                existProducts = true;
            }

            _view.onGetListProducts(existProducts , recyclerViewItemProductsInFactor , linearLayoutManager);
        }
    }


    @Override
    public void onInsertFactorAndProducts(String customerName, String customerPhone, String customerAddress, String description) {
        if (_view != null){

            if (_userStoreSelected != null && _userStoreSelected.getStoreId()>0){
                _factor.setFactorStoreId(_userStoreSelected.getStoreId());
            }
            _factor.setFactorCustomerName(customerName);
            _factor.setFactorCustomerPhone(customerPhone);
            _factor.setFactorCustomerAddress(customerAddress);
            _factor.setFactorDescription(description);


            if (_listProducts.size() > 0){
                setOnSaveFactorAndProductsClient(_factor, _listProducts, _formId ,
                        new OnSaveFactorAndProductsClient() {
                            @Override
                            public void onSaveFactor(long factorId) {
                                _intentBetweenActivity.goBackHomeFromInfoFactorActivityForResult(factorId , _activity);
                            }

                            @Override
                            public void onError(String errorMsg) {
                                _popUpWindowMassage.showMassage(errorMsg);
                            }
                        });
            }
            else {
                _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_notExistProductInFactor));
            }
        }
    }


    @Override
    public void gotoExportFactorActivity() {
        if (_view != null){
            if (checkLoginClient()){
                if (_factor.getFactorId() > 0){
                    _intentBetweenActivity.goToExportActivityForResult(_factor.getFactorId() , _activity);
                }
            }
            else {
                _intentBetweenActivity.goToHomeActivityInLoginFragment(Helpers.getUnauthenticatedResponse(_context) , _activity);
            }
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
