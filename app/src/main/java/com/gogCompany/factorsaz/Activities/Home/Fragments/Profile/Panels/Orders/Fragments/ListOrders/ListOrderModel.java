package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class ListOrderModel extends BaseModel {

    IListOrderContract.ListOrderPanelView _view;

    Context _context;
    public ListOrderModel(Context context) {
        super(context);
        this._context = context;
    }
}
