package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;

public class OfflineFactorsModel extends BaseModel {

    IOfflineFactorsContract.OfflineFactorView _view;

    IFactorRepository _iFactorRepository;
    OnGetListFactorClient _onGetListFactorClient;
    OnDeleteFactorClient _onDeleteFactorClient;

    Context _context;
    public OfflineFactorsModel(Context context) {
        super(context);
        _context = context;

        _iFactorRepository = LocalContext.factorRepository(context);
    }

    protected void setOnGetListFactorClient(String resNum , OnGetListFactorClient onGetListFactorClient){
        _onGetListFactorClient = onGetListFactorClient;

        if (resNum.equals("")){
            try {
                _onGetListFactorClient.onGetFactorAndProduct(_iFactorRepository.GetAllResult());
            }
            catch (Exception e){
                _onGetListFactorClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
        else {
            try {
                _onGetListFactorClient.onGetFactorAndProduct(_iFactorRepository.SearchFactorByResNum(resNum));
            }
            catch (Exception e){
                _onGetListFactorClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }

    protected void setOnDeleteFactorClient(long factorId, OnDeleteFactorClient onDeleteFactorClient){
        _onDeleteFactorClient = onDeleteFactorClient;
        try {
            _iFactorRepository.DeleteResult(factorId);
            _onDeleteFactorClient.OnSuccess();
        }
        catch (Exception e){
            _onDeleteFactorClient.onError(Helpers.getPublicErrorResponse(_context));
        }
    }


    public interface OnGetListFactorClient {
        void onGetFactorAndProduct(List<FactorModel> factor);
        void onError(String errorMsg);
    }

    public interface OnDeleteFactorClient {
        void OnSuccess();
        void onError(String errorMsg);
    }

}
