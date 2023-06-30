package com.gogCompany.factorsaz.Activities.PaymentPurchase;

import android.app.Activity;
import android.content.Context;
import android.util.Log;

import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.BasketPurchaseFragment.BasketPurchaseFragment;
import com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment.CompletePurchaseFragment;
import com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.PaymentPurchaseFragment.PaymentPurchaseFragment;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Retrofit.Models.PhoneStore.PurchaseInfoModel;
import ir.cafebazaar.poolakey.entity.PurchaseInfo;

public class PaymentPurchasePresenter extends PaymentPurchaseModel implements IPaymentPurchaseContract.PaymentPurchaseContractPresenter {

    IntentBetweenActivity _intentBetweenActivity;

    int _step = 0;
    PublicCodeFragmentManager _publicCodeFragmentManager;

    BasketPurchaseFragment _basketPurchaseFragment;
    PaymentPurchaseFragment _paymentPurchaseFragment;
    CompletePurchaseFragment _completePurchaseFragment;
    String _subscribeSlug;
    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    public PaymentPurchasePresenter(String subscribeSlug , Context context , Activity activity , FragmentManager fragmentManager) {
        super(context);
        this._subscribeSlug = subscribeSlug;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;


        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_purchasePaymentActivity_formFragments);
    }

    @Override
    public void onAttach(IPaymentPurchaseContract.PaymentPurchaseContractView view) {
        this._view = view;

        preparationBasketPurchaseFragment();
    }

    private void preparationBasketPurchaseFragment() {
        if (_view != null){

            _basketPurchaseFragment = BasketPurchaseFragment.newInstance(_subscribeSlug);
            _basketPurchaseFragment.setOnGetFunc(new BasketPurchaseFragment.OnGetFunc() {
                @Override
                public void goToBack() {
                    _view.goToBack();
                }

                @Override
                public void gotoLogin(String msg) {
                    goToHomeFragmentLoginWithError(msg);
                }

                @Override
                public void goToSubscribeActivityWithErrorReasonSubscribeActive() {
                    _intentBetweenActivity.goToInfoSubscribeActivity(_subscribeSlug);
                }

                @Override
                public void goToPayment(String subscribeSlug, String codeOff) {
                    preparationPaymentPurchaseFragment(subscribeSlug , codeOff);
                }
            });
            _publicCodeFragmentManager.commitFragment(_basketPurchaseFragment);
            _step = 1;
            showTabSelected();
        }
    }


    private void preparationPaymentPurchaseFragment(String subscribeSlug, String codeOff){
        if (_view != null){
            _paymentPurchaseFragment = PaymentPurchaseFragment.newInstance(subscribeSlug, codeOff , _view.getActivityResultRegistryForPaymentPurchase());
            _paymentPurchaseFragment.setOnGetFunc(new PaymentPurchaseFragment.OnGetFunc() {
                @Override
                public void gotoLogin(String msg) {
                    goToHomeFragmentLoginWithError(msg);
                }

                @Override
                public void cancelPayment() {
                    _view.goToBack();
                }

                @Override
                public void completePurchase(PurchaseInfo purchaseInfo) {
                    preparationCompletePurchaseFragment(purchaseInfo);
                }
            });
            _publicCodeFragmentManager.commitFragment(_paymentPurchaseFragment);
            _step = 2;
            showTabSelected();
        }
    }

    private void preparationCompletePurchaseFragment(PurchaseInfo purchaseInfo) {
        if (_view != null){

            PurchaseInfoModel purchaseInfoModel = new PurchaseInfoModel();
            purchaseInfoModel.setOrderId(purchaseInfo.getOrderId());
            purchaseInfoModel.setPurchaseToken(purchaseInfo.getPurchaseToken());
            purchaseInfoModel.setPayload(purchaseInfo.getPayload());
            purchaseInfoModel.setPackageName(purchaseInfo.getPackageName());
            purchaseInfoModel.setPurchaseState(purchaseInfo.getPurchaseState());
            purchaseInfoModel.setPurchaseTime(purchaseInfo.getPurchaseTime());
            purchaseInfoModel.setProductId(purchaseInfo.getProductId());
            purchaseInfoModel.setOriginalJson(purchaseInfo.getOriginalJson());
            purchaseInfoModel.setDataSignature(purchaseInfo.getDataSignature());

            _completePurchaseFragment = CompletePurchaseFragment.newInstance(purchaseInfoModel);
            _completePurchaseFragment.setOnGetFun(new CompletePurchaseFragment.OnGetFun() {
                @Override
                public void gotoLogin(String msg) {
                    goToHomeFragmentLoginWithError(msg);
                }

                @Override
                public void onGetErrorNotExistPayment() {
                    _view.goToBack();
                }

                @Override
                public void onGoToInfoOrder(String orderResNum) {
                    _intentBetweenActivity.goToInfoPurchaseActivityFromPaymentActivity(orderResNum , _activity);
                }
            });

            _publicCodeFragmentManager.commitFragment(_completePurchaseFragment);
            _step = 3;
            showTabSelected();
        }
    }


    public void showTabSelected() {
        if (_view != null){
            int white = _context.getResources().getColor(R.color.white);
            int grey = _context.getResources().getColor(R.color.black);
            int blue = _context.getResources().getColor(R.color.lightBlue_500);

            _view.getDataStepFragment(_step , white , grey , blue);
        }
    }


    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }


    private void goToHomeFragmentLoginWithError(String msgError) {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityInLoginFragment(msgError , _activity);
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }


}
