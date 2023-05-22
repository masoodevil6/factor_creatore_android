package com.gogCompany.factorsaz.Activities.Export.Fragments.Info;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemProductsInfoFactor;

import java.util.List;

import Public.Helpers;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.UserStoreModel;


public class InfoFactorPresenter extends InfoFactorModel implements IInfoFactorContract.InfoFactorPresenter {


    PopUpWindowMassage _popUpWindowMassage;

    Context _context;
    Activity _activity;
    long _factorId;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoFactorPresenter(Context context, Activity activity , long factorId) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IInfoFactorContract.InfoFactorView view) {
        _view = view;

        _view.loadingGetData();
        getDefaultImageLogo();
        getInfoFactorAndProduct();
    }

    private void getDefaultImageLogo(){
        if (_view != null){
            String logoName = getLogoNameSaved();
            Uri logoUri = Helpers.getPathFileMohrInAppImagesDirectory(_context , logoName);
            if (logoUri != null){
                _view.showImageLogo(logoUri);
            }
            else {
                _view.showImageLogo(null);
            }
        }
    }


    private void getInfoFactorAndProduct() {
        if (_view != null){
            setOnGetFactorAndProductsClient(_factorId, new OnGetFactorAndProductsClient() {
                @Override
                public void onGetFactorAndProduct(FactorModel factor, List<FactorProductModel> products) {
                    readyRecyclerViewProduct(factor , products);
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.onGetErrorFactor();
                }
            });
        }
    }


    private void readyRecyclerViewProduct(FactorModel factor , List<FactorProductModel> products){
        if (_view != null){
            if (!factor.getFactorResNum().equals("")){
                _view.finishLoadingData();
            }

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemProductsInfoFactor recyclerViewItemProductsInfoFactor = new RecyclerViewItemProductsInfoFactor(_context , products);
            _view.onGetListProductsFactor(recyclerViewItemProductsInfoFactor , linearLayoutManager);

            long totalPrice = recyclerViewItemProductsInfoFactor.calculateTotalPrice();
            _view.onGetDataInfoFactor(
                    factor.getFactorResNum() , factor.getFactorDateCreate() ,
                    factor.getFactorStoreName() , factor.getFactorStorePhone() , factor.getFactorStoreAddress() ,
                    factor.getFactorCustomerName() , factor.getFactorCustomerPhone() , factor.getFactorCustomerAddress() ,
                    factor.getFactorDescription() , Helpers.numberFormat(totalPrice)
            );
        }
    }






    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
