package com.gogCompany.factorsaz.Activities.Unit.List;

import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Activities.Unit.Info.InfoUnitModel;
import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;

import java.util.List;

import Public.Helpers;
import Room.Context.LocalContext;
import Room.Interfaces.Repository.IProductUnitRepository;
import Room.Models.ProductUnitModel;

public class ListUnitModel extends BaseModel {

    IProductUnitRepository _productUnitRepository;
    OnGetListProductUnitClient _onGetListProductUnitClient;
    PopUpWindowMassage _popUpWindowMassage;

    Context _context;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ListUnitModel(Context context) {
        super(context);
        _context = context;
        _productUnitRepository = LocalContext.productUnitRepository(context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    protected void setOnGetProductUnitClient(OnGetListProductUnitClient onGetProductUnitClient){
        _onGetListProductUnitClient = onGetProductUnitClient;
        try {
            _onGetListProductUnitClient.onGetProductUnit(_productUnitRepository.GetAllResult());
        }
        catch (Exception e){
            _onGetListProductUnitClient.onError(Helpers.getPublicErrorResponse(_context));
        }
    }





    public interface OnGetListProductUnitClient {
        void onGetProductUnit(List<ProductUnitModel> listProductUnit);
        void onError(String errorMsg);
    }
}
