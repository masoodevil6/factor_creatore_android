package com.gogCompany.factorsaz.Activities.Export.Fragments.Info;

import android.content.Context;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IFactorRepository;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;
import Room.Models.FactorWithProductsModel;

public class InfoFactorModel extends BaseModel {

    IInfoFactorContract.InfoFactorView _view;

    IFactorRepository _iFactorRepository;
    OnGetFactorAndProductsClient _onGetFactorAndProductsClient;

    Context _context;
    public InfoFactorModel(Context context) {
        super(context);
        _context = context;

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


    public interface OnGetFactorAndProductsClient {
        void onGetFactorAndProduct(FactorModel factor, List<FactorProductModel> products);
        void onError(String errorMsg);
    }
}
