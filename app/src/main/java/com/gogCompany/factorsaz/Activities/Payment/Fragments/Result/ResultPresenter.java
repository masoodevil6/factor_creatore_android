package com.gogCompany.factorsaz.Activities.Payment.Fragments.Result;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoPaymentFragmentComponent;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Retrofit.Models.Banks.ResultSubmitFinishPaymentModel;

public class ResultPresenter extends ResultModel implements IResultContract.ResultContractPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    LoadingDataLayout loadingDataLayout;

    String _orderResNum = null;

    String _resNum;
    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ResultPresenter(String resNum , Context context , Activity activity , FragmentManager fragmentManager, View _checkNet) {
        super(context);
        this._resNum = resNum;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        loadingDataLayout=new LoadingDataLayout(context , _checkNet);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IResultContract.ResultContractView view) {
        this._view = view;
        onGetResultCheck();
    }

    private void onGetResultCheck() {
        if (_view != null){
            _view.loadingGetData();

            loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetResultPayment(_resNum, new OnGetResultPayment() {
                        @Override
                        public void onGetResult(ResultSubmitFinishPaymentModel resultFinishSubmitPaymentModel) {
                            _view.stateShowBtnInfoOder(resultFinishSubmitPaymentModel.getStatus());
                            onShowInfoPayment(resultFinishSubmitPaymentModel);

                            loadingDataLayout.finishLoadingData();
                            _view.finishLoadingData();
                        }

                        @Override
                        public void onNotFindPayment(String msg) {
                            _popUpWindowMassage.showMassage(msg);
                            _view.onGetErrorNotExistPayment();
                        }

                        @Override
                        public void onGetError(String msg) {
                            loadingDataLayout.showErrorLayout();
                            _popUpWindowMassage.showMassage(msg);
                            _view.finishLoadingData();
                        }
                    });
                }
            });
        }
    }

    private void onShowInfoPayment(ResultSubmitFinishPaymentModel resultFinishSubmitPaymentModel) {
        if (_view != null){
            PublicCodeFragmentManager publicCodeFragmentManager = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_resultFragment_layoutResultPayment);
            InfoPaymentFragmentComponent infoPaymentFragmentComponent = new InfoPaymentFragmentComponent(_context , resultFinishSubmitPaymentModel);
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
