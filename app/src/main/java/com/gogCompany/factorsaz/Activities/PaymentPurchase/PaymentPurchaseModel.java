package com.gogCompany.factorsaz.Activities.PaymentPurchase;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import Retrofit.APIs.IApiCafeBazaarPaymentRequest;
import Retrofit.Context.NetworkContext;

public class PaymentPurchaseModel extends BaseModel {

    IPaymentPurchaseContract.PaymentPurchaseContractView _view;

    IApiCafeBazaarPaymentRequest apiCafeBazaarPaymentRequest;

    Context _context;
    public PaymentPurchaseModel(Context context) {
        super(context);

        this._context = context;

        apiCafeBazaarPaymentRequest = NetworkContext.ApiCafeBazaarPaymentRequest(context);
    }
}
