package com.gogCompany.factorsaz.Activities.Unit.Info;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Room.Context.LocalContext;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Models.ProductUnitModel;

public class InfoUnitModel extends BaseModel {

    IProductUnitRepository _productUnitRepository;
    //OnGetListProductUnitClient _onGetListProductUnitClient;

    public InfoUnitModel(Context context) {
        super(context);
        _productUnitRepository = LocalContext.productUnitRepository(context);
    }

    /*protected void setOnGetProductUnitClient(OnGetListProductUnitClient onGetProductUnitClient){
        _onGetListProductUnitClient = onGetProductUnitClient;
        _onGetListProductUnitClient.onGetProductUnit(_productUnitRepository.GetAllResult());
    }





    public interface OnGetListProductUnitClient {
        void onGetProductUnit(List<ProductUnitModel> listProductUnit);
    }*/

}
