package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder.InfoOrderFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders.ListOrdersFragment;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class OrderPanelPresenter extends OrderPanelModel implements IOrderPanelContract.OrderPanelPresenter {


    PublicCodeFragmentManager _publicCodeFragmentManager;
    ListOrdersFragment _listOrdersFragment;
    InfoOrderFragment _infoOrderFragment;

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
        if (_view != null){
            if (_orderResNum != null && !_orderResNum.equals("")){

                _infoOrderFragment = InfoOrderFragment.newInstance(_orderResNum);
                _infoOrderFragment.setOnGetFunc(new InfoOrderFragment.OnGetFunc() {
                    @Override
                    public void clientIsUnauthenticatedApp() {
                        _view.clientIsUnauthenticatedApp();
                    }

                    @Override
                    public void notExistOrderSelected() {
                        _orderResNum = null;
                        readyFragmentOrder();
                    }
                });
                _publicCodeFragmentManager.commitFragment(_infoOrderFragment , Variables.BACK_STACK_INFO_ORDER_SELECTED , false);

            }
            else {
                _listOrdersFragment = ListOrdersFragment.newInstance();
                _listOrdersFragment.setOnGetFunc(new ListOrdersFragment.OnGetFunc() {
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
    }

    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }
}
