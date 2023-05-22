package com.gogCompany.factorsaz.Activities.Product;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Interfaces.Repository.IUserStoreRepository;
import Room.Models.ProductUnitModel;
import Room.Models.UserStoreModel;

public class ProductModel extends BaseModel {

    IProductContract.ProductView _view;

    IProductUnitRepository _productUnitRepository;
    OnGetListUnitsClient _onGetListUnitsClient;

    Context _context;
    public ProductModel(Context context) {
        super(context);
        _context = context;

        _productUnitRepository = LocalContext.productUnitRepository(context);
    }


    protected void setOnGetListUnitsClient(OnGetListUnitsClient onGetListUnitsClient){
        if (_view != null){
            _onGetListUnitsClient = onGetListUnitsClient;

            try {
                _onGetListUnitsClient.onGetUnits(_productUnitRepository.GetAllResult());
            }
            catch (Exception e){
                _onGetListUnitsClient.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }



    public interface OnGetListUnitsClient {
        void onGetUnits(List<ProductUnitModel> listUnits);
        void onError(String errorMsg);
    }
}
