package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders.ListOrdersFragment;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class OrderPanelPresenter extends OrderPanelModel implements IOrderPanelContract.OrderPanelPresenter {


    PublicCodeFragmentManager _publicCodeFragmentManager;
    ListOrdersFragment _listOrdersFragment;

    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    String _orderResNum;
    public OrderPanelPresenter(String orderResNum , Context context , Activity activity , FragmentManager fragmentManager) {
        super(context);
        this._orderResNum = orderResNum;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.linearLayout_orderPanelFragment_formLayout);
    }


    @Override
    public void onAttach(IOrderPanelContract.OrderPanelView view) {
        this._view = view;

        readyFragmentOrder();
    }

    private void readyFragmentOrder() {
        if (_orderResNum != null && !_orderResNum.equals("")){

        }
        else {
            _listOrdersFragment = new ListOrdersFragment(new ListOrdersFragment.OnGetFunc() {
                @Override
                public void clientIsUnauthenticatedApp() {
                    _view.clientIsUnauthenticatedApp();
                }

                @Override
                public void goToInfoOrderFromResNum(String orderResNum) {
                    _orderResNum = orderResNum;
                    readyFragmentOrder();
                }
            });
            _publicCodeFragmentManager.commitFragment(_listOrdersFragment);
        }
    }

    @Override
    public void onDetach() {
        this._view = null;
    }
}
