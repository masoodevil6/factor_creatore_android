package com.gogCompany.factorsaz.Activities.InfoFactor;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Store.List.ListStoreModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IUserStoreRepository;
import Room.Models.UserStoreModel;

public class InfoFactorModel extends BaseModel {

    IUserStoreRepository _userStoreRepository;
    OnGetListStoresClient _onGetListStoresClient;

    Context _context;
    public InfoFactorModel(Context context) {
        super(context);
        _context = context;

        _userStoreRepository = LocalContext.userStoreRepository(context);
    }

    protected void setOnGetListStoresClient(OnGetListStoresClient onGetListStoresClient){
        _onGetListStoresClient = onGetListStoresClient;
        try {
            _onGetListStoresClient.onGetStores(_userStoreRepository.GetAllResult());
        }
        catch (Exception e){
            _onGetListStoresClient.onError(Helpers.getPublicErrorResponse(_context));
        }
    }



    public interface OnGetListStoresClient {
        void onGetStores(List<UserStoreModel> listStores);
        void onError(String errorMsg);
    }
}
