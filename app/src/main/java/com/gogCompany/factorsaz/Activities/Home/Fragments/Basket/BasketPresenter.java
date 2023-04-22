package com.gogCompany.factorsaz.Activities.Home.Fragments.Basket;

import android.app.Activity;
import android.content.Context;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Image.ImageFactorModel;

public class BasketPresenter extends BasketModel implements IBasketContract.BasketContractPresenter {

    Context _context;
    Activity _activity;
    public BasketPresenter(Context context, Activity activity){
        super(context);
        this._context = context;
        this._activity = activity;
    }

    @Override
    public void onAttach(IBasketContract.BasketContractView view) {

    }

    @Override
    public void onDetach() {

    }
}
