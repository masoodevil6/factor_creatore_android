package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment;

import android.app.Activity;
import android.content.Context;

import ir.cafebazaar.poolakey.entity.PurchaseInfo;

public class CompletePurchasePresenter extends CompletePurchaseModel implements ICompletePurchasePresenter.CompletePurchaseContractPresenter{

    PurchaseInfo _purchaseInfo;
    Context _context;
    Activity _activity;
    public CompletePurchasePresenter(PurchaseInfo purchaseInfo , Context context , Activity activity) {
        super(context);
        this._purchaseInfo = purchaseInfo;
        this._context = context;
        this._activity = activity;
    }

    @Override
    public void onAttach(ICompletePurchasePresenter.CompletePurchaseContractView view) {
        this._view = view;
    }

    @Override
    public void onDetach() {
        this._view = null;
    }
}
