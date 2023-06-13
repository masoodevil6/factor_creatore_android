package com.gogCompany.factorsaz.Activities.Unit.Info;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Models.ProductUnitModel;

public class InfoUnitModel extends BaseModel {

    IInfoUnitContract.InfoUnitView _view;

    IProductUnitRepository _productUnitRepository;

    OnGetInfoProductUnit _onGetInfoProductUnit;
    OnAddOrEditInfoProductUnit _onAddOrEditInfoProductUnit;

    Context _context;
    public InfoUnitModel(Context context) {
        super(context);
        _context = context;
        _productUnitRepository = LocalContext.productUnitRepository(context);
    }

    protected void setOnGetInfoProductUnit(long unitId , OnGetInfoProductUnit onGetInfoProductUnit){
        if (_view != null){
            _onGetInfoProductUnit = onGetInfoProductUnit;
            try {
                _onGetInfoProductUnit.onGetInfoProductUnit(_productUnitRepository.GetResult(unitId));
            }
            catch (Exception e){
                _onGetInfoProductUnit.onError(Helpers.getPublicErrorResponse(_context));
            }
        }
    }

    protected void setOnAddOrEditInfoProductUnit(long unitId, String unitTitle, OnAddOrEditInfoProductUnit onAddOrEditInfoProductUnit){
        if (_view != null){
            _onAddOrEditInfoProductUnit = onAddOrEditInfoProductUnit;

            if (unitId > 0){
                try {
                    ProductUnitModel productUnitModel = _productUnitRepository.GetResult(unitId);
                    productUnitModel.setProductUnitTitle(unitTitle);
                    _productUnitRepository.UpdateResult(productUnitModel);
                    _onAddOrEditInfoProductUnit.onSuccess(unitId);
                }
                catch (Exception e){
                    _onAddOrEditInfoProductUnit.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
            else {
                try {
                    ProductUnitModel productUnitModel = new ProductUnitModel();
                    productUnitModel.setProductUnitTitle(unitTitle);
                    long newUnitId = _productUnitRepository.InsertResult(productUnitModel);
                    _onAddOrEditInfoProductUnit.onSuccess(newUnitId);
                }
                catch (Exception e){
                    _onAddOrEditInfoProductUnit.onError(Helpers.getPublicErrorResponse(_context));
                }
            }
        }
    }



    public interface OnGetInfoProductUnit{
        void onGetInfoProductUnit(ProductUnitModel productUnitModel);
        void onError(String errorMsg);
    }

    public interface OnAddOrEditInfoProductUnit{
        void onSuccess(long unitId);
        void onError(String errorMsg);
    }

}
