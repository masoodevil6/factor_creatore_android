package com.gogCompany.factorsaz.Activities.Payment;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

public class PaymentModel extends BaseModel {

    IPaymentContract.PaymentContractView _view;

    public PaymentModel(Context context) {
        super(context);
    }
}
