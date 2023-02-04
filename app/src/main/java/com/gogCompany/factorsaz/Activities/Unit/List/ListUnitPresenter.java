package com.gogCompany.factorsaz.Activities.Unit.List;

import android.content.Context;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemUnits;

import java.util.List;

import Room.Models.ProductUnitModel;

public class ListUnitPresenter extends ListUnitModel implements IListUnitContract.ListUnitPresenter {

    IListUnitContract.ListUnitView _view;

    Context _context;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ListUnitPresenter(Context context){
        super(context);
        _context = context;


    }

    @Override
    public void onAttach(IListUnitContract.ListUnitView view) {
        _view = view;
        getListUnits();
    }

    private void getListUnits() {

        setOnGetProductUnitClient(new OnGetListProductUnitClient() {
            @Override
            public void onGetProductUnit(List<ProductUnitModel> listProductUnit) {

                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

                RecyclerViewItemUnits recyclerViewItemUnits = new RecyclerViewItemUnits(_context, listProductUnit, new RecyclerViewItemUnits.OnClickItemUnit() {
                    @Override
                    public void onClickEditIcon(long unitId) {

                    }

                    @Override
                    public void onClickDeleteIcon(long unitId) {

                    }
                });

                _view.onGetListUnits(recyclerViewItemUnits , linearLayoutManager);
            }
            @Override
            public void onError(String errorMsg) {
                _popUpWindowMassage.showMassage(errorMsg);
            }
        });
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
