package com.gogCompany.factorsaz.Activities.InfoFactor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemProductsInFactor;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Public.Variables;
import Room.Models.FactorProductModel;
import Room.Models.UserStoreModel;

public class InfoFactorPresenter extends InfoFactorModel implements IInfoFactorContract.InfoFactorPresenter {

    IInfoFactorContract.InfoFactorView _view;
    ButtonSubmitData _buttonSubmitData;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    DialogConfirmDelete _dialogConfirmDelete;

    List<UserStoreModel> _listStores = new ArrayList<>();
    List<FactorProductModel> _listProducts = new ArrayList<>();

    Context _context;
    Activity _activity;
    long _factorId =0;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoFactorPresenter(Context context , Activity activity, long factorId, View btnAddFactor) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;

        _buttonSubmitData = new ButtonSubmitData(
                btnAddFactor,
                context.getString(R.string.button_infoFactorActivity_btnAddFactor),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        //_view.onClickSubmitDataStore();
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
            //////============
        }

        getListStoresClient();
    }


    ////==============================================
    //// stores
    ////==============================================
    private void getListStoresClient() {
        setOnGetListStoresClient(new OnGetListStoresClient() {
            @Override
            public void onGetStores(List<UserStoreModel> listStores) {
                _listStores = listStores;
                readyListStores();
            }

            @Override
            public void onError(String errorMsg) {
                _popUpWindowMassage.showMassage(errorMsg);
            }
        });
    }

    private void readyListStores(){
        List<String> litTitleStore = new ArrayList<>();
        for (UserStoreModel itemStore: _listStores ) {
            litTitleStore.add(itemStore.getStoreName());
        }

        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(_context , android.R.layout.simple_spinner_item , litTitleStore);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        _view.onGetListStoreClient(arrayAdapter);

        if (litTitleStore.size() > 0){
            onGetTitleStoreSelected(litTitleStore.get(0));
        }
    }

    @Override
    public void onGetTitleStoreSelected(String titleStore) {
        for (UserStoreModel itemStore: _listStores ) {
            if (titleStore.equals(itemStore.getStoreName())){
                _view.onGetInfoStoreSelected(itemStore.getStoreName() , itemStore.getStorePhone() , itemStore.getStoreAddress());
                break;
            }
        }
    }

    @Override
    public void onGoToAddStoreFroResult() {
        _intentBetweenActivity.goToInfoStoreActivityForResult(0 , _activity);
    }

    @Override
    public void getResultInfoStoreActivity(int requestCode, int resultCode) {
        if (requestCode == Variables.REQUEST_CODE_ADD_STORE_ACTIVITY && resultCode == Activity.RESULT_OK){
            getListStoresClient();
        }
    }





    ////==============================================
    //// products
    ////==============================================

    @Override
    public void onGoToAddProductActivity() {
        _intentBetweenActivity.goToProductActivityForResult(new FactorProductModel() , -1 , _activity);
    }

    @Override
    public void getResultInfoProductActivity(int requestCode, int resultCode, Intent data) {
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

    private void readyRecyclerViewProduct(){
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
        RecyclerViewItemProductsInFactor recyclerViewItemProductsInFactor =
                new RecyclerViewItemProductsInFactor(_context, _listProducts, new RecyclerViewItemProductsInFactor.OnClickItemProduct() {
                    @Override
                    public void onClickEditIcon(FactorProductModel productModel ,int position) {
                        _intentBetweenActivity.goToProductActivityForResult(productModel, position , _activity);
                    }

                    @Override
                    public void onClickDeleteIcon(FactorProductModel productModel  ,int position) {
                        _dialogConfirmDelete.show(position,
                                new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                                    @Override
                                    public void doDelete(long requestId) {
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
        _view.onGetListStores(recyclerViewItemProductsInFactor , linearLayoutManager);
    }




    @Override
    public void onDetach() {
        _view = null;
    }


}
