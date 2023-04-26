package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class OrderPanelModel extends BaseModel {

    IOrderPanelContract.OrderPanelView _view;

    Context _context;
    public OrderPanelModel(Context context) {
        super(context);
        this._context = context;
    }
}
