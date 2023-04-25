package com.gogCompany.factorsaz.Activities.Payment.Fragments.Result;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;

import Retrofit.Models.Banks.ResultSubmitFinishPaymentModel;

public class ResultPresenter extends ResultModel implements IResultContract.ResultContractPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    LoadingDataLayout loadingDataLayout;

    String _orderResNum = null;

    String _resNum;
    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ResultPresenter(String resNum , Context context , Activity activity , View _checkNet) {
        super(context);
        this._resNum = resNum;
        this._context = context;
        this._activity = activity;

        loadingDataLayout=new LoadingDataLayout(context , _checkNet);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IResultContract.ResultContractView view) {
        this._view = view;
        onGetResultCheck();
    }

    private void onGetResultCheck() {
        _view.loadingGetData();

        loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                setOnGetResultPayment(_resNum, new OnGetResultPayment() {
                    @Override
                    public void onGetResult(ResultSubmitFinishPaymentModel resultFinishSubmitPaymentModel) {
                        _view.stateShowBtnInfoOder(resultFinishSubmitPaymentModel.getStatus());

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


    @Override
    public void goToInfoOrder() {
        if (_orderResNum != null && !_orderResNum.equals("")){
            _view.onGoToInfoOrder(_orderResNum);
        }
    }


    @Override
    public void onDetach() {
        this._view = null;
    }


}
