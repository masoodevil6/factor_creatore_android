package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.Payment.Fragments.Result.ResultModel;
import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoPaymentFragmentComponent;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.Models.Banks.ResultSubmitFinishPaymentModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;
import Retrofit.Models.PhoneStore.PurchaseInfoModel;
import ir.cafebazaar.poolakey.entity.PurchaseInfo;

public class CompletePurchasePresenter extends CompletePurchaseModel implements ICompletePurchasePresenter.CompletePurchaseContractPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    LoadingDataLayout loadingDataLayout;

    String _orderResNum;

    PurchaseInfoModel _purchaseInfoModel;
    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    public CompletePurchasePresenter(PurchaseInfoModel purchaseInfoModel , Context context , Activity activity  , FragmentManager fragmentManager , View checkNet) {
        super(context);
        this._purchaseInfoModel = purchaseInfoModel;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(ICompletePurchasePresenter.CompletePurchaseContractView view) {
        this._view = view;

        onGetCompletePurchase();
    }

    private void onGetCompletePurchase() {
        if (_view != null){
            _view.loadingGetData();

            loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {

                    setOnGetCompletePayment(_purchaseInfoModel, new OnGetCompletePayment() {
                        @Override
                        public void onGetResult(PhoneStorePurchaseModel phoneStorePurchaseModel) {
                            _orderResNum = phoneStorePurchaseModel.getResNum();

                            _view.stateShowBtnInfoOder(phoneStorePurchaseModel.isPurchaseStatus());
                            onShowInfoPayment(phoneStorePurchaseModel);

                            loadingDataLayout.finishLoadingData();
                            _view.finishLoadingData();
                        }

                        @Override
                        public void onNotFindPayment(String msg) {
                            _popUpWindowMassage.showMassage(msg);

                            Helpers.setOnTimeoutAction(new Helpers.OnTimeoutAction() {
                                @Override
                                public void run() {
                                    _view.onGetErrorNotExistPayment();
                                }
                            });
                        }

                        @Override
                        public void onGetError(String msg, boolean Unauthenticated) {
                            if (Unauthenticated){
                                _view.gotoLogin(msg);
                            }
                            else {
                                _popUpWindowMassage.showMassage(msg);
                            }
                            loadingDataLayout.showErrorLayout();
                            _view.finishLoadingData();
                        }
                    });

                }
            });
        }
    }

    private void onShowInfoPayment(PhoneStorePurchaseModel phoneStorePurchaseModel) {
        if (_view != null){
            PublicCodeFragmentManager publicCodeFragmentManager = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_completePurchaseFragment_layoutResultPayment);
            InfoPaymentFragmentComponent infoPaymentFragmentComponent = new InfoPaymentFragmentComponent(_context , phoneStorePurchaseModel);
            publicCodeFragmentManager.commitFragment(infoPaymentFragmentComponent);
        }
    }


    @Override
    public void goToInfoOrder() {
        if (_view != null){
            if (_orderResNum != null && !_orderResNum.equals("")){
                _view.onGoToInfoOrder(_orderResNum);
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
