package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class PurchasePanelModel extends BaseModel {

    IPurchasePanelContract.PurchasePanelView _view;

    Context _context;
    public PurchasePanelModel(Context context) {
        super(context);

        this._context = context;
    }
}
