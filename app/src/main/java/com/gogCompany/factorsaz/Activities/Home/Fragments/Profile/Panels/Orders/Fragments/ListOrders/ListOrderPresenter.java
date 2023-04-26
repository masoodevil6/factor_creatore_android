package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders;

import android.app.Activity;
import android.content.Context;

public class ListOrderPresenter extends ListOrderModel implements IListOrderContract.ListOrderPanelPresenter{

    Context _context;
    Activity _activity;
    public ListOrderPresenter(Context context , Activity activity) {
        super(context);
        this._context = context;
        this._activity = activity;
    }

    @Override
    public void onAttach(IListOrderContract.ListOrderPanelView view) {
        this._view = view;
    }

    @Override
    public void onDetach() {
        this._view =null;
    }
}
