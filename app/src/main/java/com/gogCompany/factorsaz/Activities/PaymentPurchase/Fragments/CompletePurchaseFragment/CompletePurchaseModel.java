package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import ir.cafebazaar.poolakey.entity.PurchaseInfo;

public class CompletePurchaseModel extends BaseModel {

    ICompletePurchasePresenter.CompletePurchaseContractView _view;

    Context _context;
    public CompletePurchaseModel(Context context) {
        super(context);
        this._context = context;

    }
}
