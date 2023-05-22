package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.PaymentPurchaseFragment;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;

import androidx.activity.result.ActivityResultRegistry;
import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.payments.cafeBazaar.CafeBazaarPaymentService;
import com.gogCompany.factorsaz.payments.cafeBazaar.CafeBazaarProductPaymentService;
import com.gogCompany.factorsaz.payments.cafeBazaar.ICafeBazaarService;

import Public.Helpers;
import Retrofit.Models.PhoneStore.ResultSaveBasketCafeBazaarModel;
import ir.cafebazaar.poolakey.entity.PurchaseInfo;
import ir.cafebazaar.poolakey.request.PurchaseRequest;

public class PaymentPurchasePresenter extends PaymentPurchaseModel implements IPaymentPurchaseContract.PaymentPurchaseContractPresenter {

    LoadingDataLayout loadingDataLayout;
    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    CafeBazaarProductPaymentService _cafeBazaarPaymentService;

    String _subscribeSlug;
    String _codeOff;
    Context _context;
    Activity _activity;
    ActivityResultRegistry _activityResultRegistry;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public PaymentPurchasePresenter(String subscribeSlug , String codeOff , Context context , Activity activity , View checkNet , ActivityResultRegistry activityResultRegistry) {
        super(context);
        this._subscribeSlug = subscribeSlug;
        this._codeOff = codeOff;
        this._context = context;
        this._activity = activity;
        this._activityResultRegistry = activityResultRegistry;

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _cafeBazaarPaymentService = new CafeBazaarProductPaymentService(_context);
    }

    @Override
    public void onAttach(IPaymentPurchaseContract.PaymentPurchaseContractView view) {
        this._view = view;

        getRsaPhoneStore();
    }

    private void getRsaPhoneStore() {
        if (_view != null){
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
    }


    private void preparationPaymentPhoneStore(ResultSaveBasketCafeBazaarModel resultSaveBasketCafeBazaarModel) {
        if (_view != null){
            _cafeBazaarPaymentService.startService(resultSaveBasketCafeBazaarModel.getRsa(), new ICafeBazaarService.IStartConnection() {
                @Override
                public void connectionSucceed() {
                    startPaymentPurchase(resultSaveBasketCafeBazaarModel);
                }

                @Override
                public void connectionFailed(Throwable throwable) {
                    loadingDataLayout.showErrorLayout();
                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_isErrorInConnectPhoneStorePayment));
                }

                @Override
                public void disconnected() {
                    loadingDataLayout.showErrorLayout();
                }
            });
        }
    }

    private void startPaymentPurchase(ResultSaveBasketCafeBazaarModel resultSaveBasketCafeBazaarModel) {
        if (_view != null){
            PurchaseRequest purchaseRequest = _cafeBazaarPaymentService.getPurchaseRequest(
                    resultSaveBasketCafeBazaarModel.getSku() ,
                    resultSaveBasketCafeBazaarModel.getRes() ,
                    resultSaveBasketCafeBazaarModel.getJwt()
            );
            _cafeBazaarPaymentService.gotoProductPayment(purchaseRequest, _activityResultRegistry, new ICafeBazaarService.IStartPayment() {
                @Override
                public void purchaseFlowBegan() {

                }

                @Override
                public void failedToBeginFlow(Throwable throwable) {
                    loadingDataLayout.showErrorLayout();
                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_isErrorInConnectPhoneStorePayment));
                }

                @Override
                public void purchaseSucceed(PurchaseInfo purchaseInfo) {
                    _view.competePurchase(purchaseInfo);
                }

                @Override
                public void purchaseCanceled() {
                    _popUpWindowMassage.showMassage(_context.getString(R.string.Error_cancelPhoneStorePayment));

                    Helpers.setOnTimeoutAction(new Helpers.OnTimeoutAction() {
                        @Override
                        public void run() {
                            _view.cancelPayment();
                        }
                    });

                }

                @Override
                public void purchaseFailed(Throwable throwable) {
                    loadingDataLayout.showErrorLayout();
                    _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_isErrorInConnectPhoneStorePayment));
                }
            });
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
        if (_cafeBazaarPaymentService != null){
            _cafeBazaarPaymentService.onStopService();
        }
    }
}
