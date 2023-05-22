package com.gogCompany.factorsaz.Activities.Payment.Fragments.Payment;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Basket.BasketModel;
import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoPriceBasketFragmentComponent;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPayment;

import java.util.List;

import Public.Helpers;
import Retrofit.Models.Banks.BankModel;
import Retrofit.Models.Banks.ResultReadyForRequestPaymentModel;
import Retrofit.Models.Banks.ResultSubmitRequestPaymentModel;
import Retrofit.Models.CodeOff.ResultCheckCodeOffModel;
import Retrofit.Models.Orders.OrderInfoPriceModel;
import Retrofit.Models.Orders.ResultListBasketModel;

public class PaymentPresenter extends PaymentModel implements IPaymentContract.PaymentContractPresenter {

    LoadingDataLayout loadingDataLayout;
    PopUpWindowMassage _popUpWindowMassage;
    ButtonSubmitData _buttonCheckCodeOff , _buttonGoToPayment;

    String _bankName = "";
    String _codeOff = "";

    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public PaymentPresenter(Context context , Activity activity , FragmentManager fragmentManager , View _checkNet , View _layoutBtnGoToPayment , View _layoutBtnCheckCodeOff) {
        super(context);
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        loadingDataLayout=new LoadingDataLayout(context , _checkNet);
        _popUpWindowMassage = new PopUpWindowMassage(_context);

        _buttonCheckCodeOff = new ButtonSubmitData(
                _layoutBtnCheckCodeOff,
                context.getString(R.string.button_paymentActivity_btnCheckCodeOff),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        checkCodeOff();
                    }
                });

        _buttonGoToPayment = new ButtonSubmitData(
                _layoutBtnGoToPayment,
                context.getString(R.string.button_paymentActivity_btnGoPayment),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        checkForPayment();
                    }
                });
    }




    @Override
    public void onAttach(IPaymentContract.PaymentContractView view) {
        _view = view;

        getListPayments();
    }



    private void getListPayments() {
        if (_view != null){
            _view.loadingGetData();

            loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetListPayments(new OnGetListPayments() {
                        @Override
                        public void onGetListPayment(ResultReadyForRequestPaymentModel resultReadyForRequestPaymentModel) {
                            readyRecyclerViewItemPayment(resultReadyForRequestPaymentModel.getListPayments() , resultReadyForRequestPaymentModel.getInfoPrice());

                            loadingDataLayout.finishLoadingData();
                            _view.finishLoadingData();
                        }

                        @Override
                        public void onGetError(String msg) {
                            _popUpWindowMassage.showMassage(msg);
                            _view.finishLoadingData();
                            loadingDataLayout.showErrorLayout();
                        }
                    });
                }
            });
        }
    }



    private void readyRecyclerViewItemPayment(List<BankModel> listBanks, OrderInfoPriceModel infoPrice) {
        if (_view != null){
            boolean existPayment = false;
            if (listBanks.size() > 0){
                existPayment = true;
            }

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            RecyclerViewItemPayment recyclerViewItemPayment = new RecyclerViewItemPayment(_context, listBanks, new RecyclerViewItemPayment.OnClickItemPayment() {
                @Override
                public void onclickItemPayment(String paymentName) {
                    _bankName = paymentName;
                }
            });

            _view.onGetListPayment(recyclerViewItemPayment , linearLayoutManager , existPayment);

            InfoPriceBasketFragmentComponent infoPriceBasketFragmentComponent = new InfoPriceBasketFragmentComponent(_context , infoPrice);
            PublicCodeFragmentManager publicCodeFragmentManager_forInfoPrice = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_PaymentFragmentPayment_layoutInfoPrice);
            publicCodeFragmentManager_forInfoPrice.commitFragment(infoPriceBasketFragmentComponent );
        }
    }




    private void checkCodeOff() {
        if (_view != null){
            _buttonCheckCodeOff.showProgress();
            _codeOff = _view.onGetInputCodeOff();
            if (!_codeOff.equals("")){

                setOnCheckCodeOff(_codeOff, new OnGetCheckCodeOff() {
                    @Override
                    public void onGetResultCheck(ResultCheckCodeOffModel resultCheckCodeOffModel) {
                        _buttonCheckCodeOff.showButton();

                        int backgroundColor = getBackgroundResultCheckCodeOff(resultCheckCodeOffModel.getStatus());

                        _view.onGetResultCheckCodeOff(backgroundColor , resultCheckCodeOffModel.getTitle());
                    }

                    @Override
                    public void onGetError(String msg) {
                        _popUpWindowMassage.showMassage(msg);
                        _buttonCheckCodeOff.showButton();
                    }
                });

            }
            else {
                int backgroundColor = getBackgroundResultCheckCodeOff(false);
                _view.onGetResultCheckCodeOff(backgroundColor , _context.getString(R.string.textView_paymentActivity_errorEmptyInputCodeOff));
                _buttonCheckCodeOff.showButton();
            }
        }
    }

    public int getBackgroundResultCheckCodeOff(boolean status){
        if (_view != null){
            int backgroundColor = _context.getResources().getColor(R.color.red_danger);
            if (status){
                backgroundColor =  _context.getResources().getColor(R.color.green_success);
            }
            return backgroundColor;
        }
        return 0;
    }


    private void checkForPayment() {
        if (_view != null){
            _buttonGoToPayment.showProgress();
            _codeOff = _view.onGetInputCodeOff();
            setOnCheckGoToPayment(_codeOff, _bankName, new OnCheckGoToPayment() {
                @Override
                public void onGetResultCheck(ResultSubmitRequestPaymentModel resultSubmitRequestPaymentModel) {
                    if (resultSubmitRequestPaymentModel.isStatus()){
                        _view.goToUrlRequestPayment(resultSubmitRequestPaymentModel.getUrl());
                    }
                    else {
                        _popUpWindowMassage.showMassage(resultSubmitRequestPaymentModel.getTitle());
                    }

                    _buttonGoToPayment.showButton();
                }

                @Override
                public void onGetError(String msg) {
                    _popUpWindowMassage.showMassage(msg);
                    _buttonGoToPayment.showButton();
                }
            });
        }
    }






    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
