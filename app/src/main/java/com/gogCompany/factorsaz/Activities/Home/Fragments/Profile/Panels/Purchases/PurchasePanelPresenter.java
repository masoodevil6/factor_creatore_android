package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.InfoPurchase.InfoPurchaseFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.ListPurchases.ListPurchasesFragment;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class PurchasePanelPresenter extends PurchasePanelModel implements IPurchasePanelContract.PurchasePanelPresenter{

    PublicCodeFragmentManager _publicCodeFragmentManager;
    IntentBetweenActivity _intentBetweenActivity;

    ListPurchasesFragment _listPurchasesFragment;
    InfoPurchaseFragment _infoPurchaseFragment;

    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    String _purchaseResNum;
    boolean _existBackStack;
    public PurchasePanelPresenter(String purchaseResNum , boolean existBackStack , Context context , Activity activity , FragmentManager fragmentManager) {
        super(context);
        this._purchaseResNum = purchaseResNum;
        this._existBackStack = existBackStack;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.linearLayout_PurchasePanelActivity_formLayout);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IPurchasePanelContract.PurchasePanelView view) {
        this._view = view;

        readyFragmentPurchase();
    }

    private void readyFragmentPurchase() {
        if (_view != null){
            if (_purchaseResNum != null && !_purchaseResNum.equals("")){
                _infoPurchaseFragment = InfoPurchaseFragment.newInstance(_purchaseResNum);
                _infoPurchaseFragment.setOnGetFunc( new InfoPurchaseFragment.OnGetFunc() {
                    @Override
                    public void clientIsUnauthenticatedApp(String errorMsg) {
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }

                    @Override
                    public void notExistPurchaseSelected() {
                        _purchaseResNum = null;
                        readyFragmentPurchase();
                    }
                });

                if (_existBackStack){
                    _publicCodeFragmentManager.commitFragment(_infoPurchaseFragment , Variables.BACK_STACK_INFO_PURCHASE_SELECTED , false);
                }
                else {
                    _publicCodeFragmentManager.commitFragment(_infoPurchaseFragment);
                }

            }
            else {
                _listPurchasesFragment = ListPurchasesFragment.newInstance();
                _listPurchasesFragment.setOnGetFunc(new ListPurchasesFragment.OnGetFunc() {
                    @Override
                    public void clientIsUnauthenticatedApp(String errorMsg) {
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }

                    @Override
                    public void goToInfoOrderFromResNum(String purchaseResNum) {
                        _purchaseResNum = purchaseResNum;
                        readyFragmentPurchase();
                    }
                });

                _publicCodeFragmentManager.commitFragment(_listPurchasesFragment);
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
