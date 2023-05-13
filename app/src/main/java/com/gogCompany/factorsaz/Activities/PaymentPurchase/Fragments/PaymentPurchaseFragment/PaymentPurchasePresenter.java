package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.PaymentPurchaseFragment;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;

import Retrofit.Models.PhoneStore.ResultSaveBasketCafeBazaarModel;

public class PaymentPurchasePresenter extends PaymentPurchaseModel implements IPaymentPurchaseContract.PaymentPurchaseContractPresenter {

    LoadingDataLayout loadingDataLayout;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;

    String _subscribeSlug;
    String _codeOff;
    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public PaymentPurchasePresenter(String subscribeSlug , String codeOff , Context context , Activity activity , View checkNet) {
        super(context);
        this._subscribeSlug = subscribeSlug;
        this._codeOff = codeOff;
        this._context = context;
        this._activity = activity;

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IPaymentPurchaseContract.PaymentPurchaseContractView view) {
        this._view = view;

        getRsaPhoneStore();
    }

    private void getRsaPhoneStore() {
        _view.showLoadingText();

        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {

                setOnGetRsaPhoneStore(_subscribeSlug , _codeOff , new OnGetRsaPhoneStore() {
                    @Override
                    public void onGetData(ResultSaveBasketCafeBazaarModel resultSaveBasketCafeBazaarModel) {
                        preparationPaymentPhoneStore(resultSaveBasketCafeBazaarModel);
                    }

                    @Override
                    public void onGetError(String errorMsg, boolean Unauthenticated) {
                        if (Unauthenticated){
                            _view.gotoLogin(errorMsg);
                        }
                        else {
                            _popUpWindowMassage.showMassage(errorMsg);
                        }
                        _view.hideLoadingText();
                    }
                });

            }
        });
    }


    private void preparationPaymentPhoneStore(ResultSaveBasketCafeBazaarModel resultSaveBasketCafeBazaarModel) {

    }

    @Override
    public void onDetach() {
        this._view = null;
    }
}
