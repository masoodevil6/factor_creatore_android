package com.gogCompany.factorsaz.Activities.InfoFactor;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Store.List.ListStoreModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Interfaces.Repository.IUserStoreRepository;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.FactorWithProductsModel;
import Room.Models.UserStoreModel;

public class InfoFactorModel extends BaseModel {

    IInfoFactorContract.InfoFactorView _view;

    IUserStoreRepository _userStoreRepository;
    IFactorRepository _iFactorRepository;
    OnGetFactorAndProductsClient _onGetFactorAndProductsClient;
    OnGetListStoresClient _onGetListStoresClient;
    OnSaveFactorAndProductsClient _onSaveFactorAndProductsClient;

    Context _context;
    public InfoFactorModel(Context context) {
        super(context);
        _context = context;

        _userStoreRepository = LocalContext.userStoreRepository(context);
        _iFactorRepository = LocalContext.factorRepository(context);
    }

    protected void setOnGetFactorAndProductsClient(long factorId , OnGetFactorAndProductsClient onGetFactorAndProductsClient){
        if (_view != null){
            _onGetFactorAndProductsClient = onGetFactorAndProductsClient;
            try {
                FactorWithProductsModel info = _iFactorRepository.GetInfoFactor(factorId);
                _onGetFactorAndProductsClient.onGetFactorAndProduct(info.factor , info.products);
            }
            catch (Exception e){
                _onGetFactorAndProductsClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }

    protected void setOnGetListStoresClient(OnGetListStoresClient onGetListStoresClient){
        if (_view != null){
            _onGetListStoresClient = onGetListStoresClient;
            try {
                _onGetListStoresClient.onGetStores(_userStoreRepository.GetAllResult());
            }
            catch (Exception e){
                _onGetListStoresClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }

    protected void setOnDeleteStoreClient(long storeId , OnDeleteStoreClient onDeleteStoreClient){
        if (_view != null){
            try {
                _userStoreRepository.DeleteResult(storeId);
                onDeleteStoreClient.onSuccess();
            }
            catch (Exception e){
                onDeleteStoreClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }





    protected void setOnSaveFactorAndProductsClient(FactorModel factor, List<FactorProductModel> products , long formId,OnSaveFactorAndProductsClient onSaveFactorAndProductsClient ){
        if (_view != null){
            _onSaveFactorAndProductsClient = onSaveFactorAndProductsClient;
            factor.setFormId(formId);

            if (factor.getFactorId() > 0){
                try {
                    _iFactorRepository.updateInfoFactor(factor , products);
                    _onSaveFactorAndProductsClient.onSaveFactor(factor.getFactorId());
                }
                catch (Exception e){
                    _onSaveFactorAndProductsClient.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
            else {
                try {
                    long factorId = _iFactorRepository.insertInfoFactor(factor , products);
                    _onSaveFactorAndProductsClient.onSaveFactor(factorId);
                }
                catch (Exception e){
                    _onSaveFactorAndProductsClient.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
        }
    }


    public interface OnGetFactorAndProductsClient {
        void onGetFactorAndProduct(FactorModel factor, List<FactorProductModel> products);
        void onError(String errorMsg);
    }

    public interface OnDeleteStoreClient {
        void onSuccess();
        void onError(String errorMsg);
    }

    public interface OnSaveFactorAndProductsClient {
        void onSaveFactor(long factorId);
        void onError(String errorMsg);
    }

    public interface OnGetListStoresClient {
        void onGetStores(List<UserStoreModel> listStores);
        void onError(String errorMsg);
    }
}
