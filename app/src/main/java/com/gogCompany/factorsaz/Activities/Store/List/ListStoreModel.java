package com.gogCompany.factorsaz.Activities.Store.List;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Unit.List.ListUnitModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IUserStoreRepository;
import Room.Models.ProductUnitModel;
import Room.Models.UserStoreModel;

public class ListStoreModel extends BaseModel {

    IListStoreContract.ListStoreView _view;

    IUserStoreRepository _userStoreRepository;
    OnGetListStoresClient _onGetListStoresClient;
    OnDeleteStoreClient _onDeleteStoreClient;

    Context _context;
    public ListStoreModel(Context context) {
        super(context);
        _context =context;
        _userStoreRepository =LocalContext.userStoreRepository(context);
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
            _onDeleteStoreClient = onDeleteStoreClient;
            try {
                _userStoreRepository.DeleteResult(storeId);
                _onDeleteStoreClient.onSuccess();
            }
            catch (Exception e){
                _onDeleteStoreClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }




    public interface OnGetListStoresClient {
        void onGetStores(List<UserStoreModel> listStores);
        void onError(String errorMsg);
    }

    public interface OnDeleteStoreClient {
        void onSuccess();
        void onError(String errorMsg);
    }
}
