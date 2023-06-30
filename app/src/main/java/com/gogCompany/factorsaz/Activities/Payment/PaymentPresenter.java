package com.gogCompany.factorsaz.Activities.Payment;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.Payment.Fragments.Payment.PaymentFragment;
import com.gogCompany.factorsaz.Activities.Payment.Fragments.Result.ResultFragment;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

public class PaymentPresenter extends PaymentModel implements IPaymentContract.PaymentContractPresenter  {

    IntentBetweenActivity _intentBetweenActivity;

    int _step = 0;
    PublicCodeFragmentManager _publicCodeFragmentManager;
    PaymentFragment _paymentFragment;
    ResultFragment _resultFragment;

    String _resNum;
    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    public PaymentPresenter(String resNum , Context context ,   Activity activity , FragmentManager fragmentManager) {
        super(context);
        this._resNum = resNum;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_paymentActivity_formFragments);
    }

    @Override
    public void onAttach(IPaymentContract.PaymentContractView view) {
        this._view = view;

        preparationPaymentFragment();
    }

    private void preparationPaymentFragment() {
        if (_view != null){
            if (_resNum == null || _resNum.equals("")){
                _paymentFragment = PaymentFragment.newInstance();
                _paymentFragment.setOnGoToFoPayment(new PaymentFragment.OnGoToFoPayment() {
                    @Override
                    public void goToPayment(String urlPayment) {
                        goToUrlRequestPayment(urlPayment);
                    }
                });
                _publicCodeFragmentManager.commitFragment(_paymentFragment);
                _step = 1;
                showTabSelected();
            }
            else {
                _resultFragment = ResultFragment.newInstance(_resNum);
                _resultFragment.setOnGetFun(new ResultFragment.OnGetFun() {
                    @Override
                    public void onGetErrorNotExistPayment() {
                        _publicCodeFragmentManager.deleteAllFragments();
                        _resNum = null;
                        preparationPaymentFragment();
                    }

                    @Override
                    public void onGoToInfoOrder(String orderResNum) {
                        _intentBetweenActivity.goToPurchasePanelActivity(orderResNum);
                    }
                });
                _publicCodeFragmentManager.commitFragment(_resultFragment);
                _step = 2;
                showTabSelected();
            }
        }
    }


    private void goToUrlRequestPayment(String urlPayment) {
        if (_view != null){
            _publicCodeFragmentManager.deleteAllFragments();
            _intentBetweenActivity.goToUrlSubmitPayment(_activity , urlPayment);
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


    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }


}
