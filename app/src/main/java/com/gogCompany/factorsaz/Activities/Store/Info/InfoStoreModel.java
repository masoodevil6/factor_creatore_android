package com.gogCompany.factorsaz.Activities.Store.Info;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IUserStoreRepository;
import Room.Models.ProductUnitModel;
import Room.Models.UserStoreModel;

public class InfoStoreModel extends BaseModel {

    IInfoStoreContract.InfoStoreView _view;

    IUserStoreRepository _userStoreRepository;
    OnGetInfoStore _onGetInfoStore;
    OnAddOrEditInfoStore _onAddOrEditInfoStore;

    Context _context;
    public InfoStoreModel(Context context) {
        super(context);
        _context = context;

        _userStoreRepository = LocalContext.userStoreRepository(context);
    }

    protected void setOnGetInfoStore(long storeId , OnGetInfoStore onGetInfoStore){
        if (_view != null){
            _onGetInfoStore = onGetInfoStore;
            try {
                _onGetInfoStore.onGetInfoStore(_userStoreRepository.GetResult(storeId));
            }
            catch (Exception e){
                _onGetInfoStore.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }

    protected void setOnAddOrEditInfoStore(long storeId, String storeName, String storePhone,String storeAddress, OnAddOrEditInfoStore onAddOrEditInfoStore){
        if (_view != null){
            _onAddOrEditInfoStore = onAddOrEditInfoStore;

            if (storeId > 0){
                try {
                    UserStoreModel userStoreModel = _userStoreRepository.GetResult(storeId);
                    userStoreModel.setStoreName(storeName);
                    userStoreModel.setStoreAddress(storeAddress);
                    userStoreModel.setStorePhone(storePhone);
                    _userStoreRepository.UpdateResult(userStoreModel);
                    _onAddOrEditInfoStore.onSuccess(storeId);
                }
                catch (Exception e){
                    _onAddOrEditInfoStore.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
            else {
                try {
                    UserStoreModel userStoreModel = new UserStoreModel();
                    userStoreModel.setStoreName(storeName);
                    userStoreModel.setStoreAddress(storeAddress);
                    userStoreModel.setStorePhone(storePhone);
                    long newStoreId = _userStoreRepository.InsertResult(userStoreModel);
                    _onAddOrEditInfoStore.onSuccess(newStoreId);
                }
                catch (Exception e){
                    _onAddOrEditInfoStore.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
        }
    }



    public interface OnGetInfoStore{
        void onGetInfoStore(UserStoreModel userStoreModel);
        void onError(String errorMsg);
    }

    public interface OnAddOrEditInfoStore{
        void onSuccess(long storeId);
        void onError(String errorMsg);
    }
}
