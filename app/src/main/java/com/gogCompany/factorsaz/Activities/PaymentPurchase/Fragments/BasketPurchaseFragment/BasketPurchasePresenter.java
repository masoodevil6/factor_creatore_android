package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.BasketPurchaseFragment;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Activities.Payment.Fragments.Payment.PaymentModel;
import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoPriceBasketFragmentComponent;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFormSelectedInSubscribe;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CodeOff.ResultCheckCodeOffModel;
import Retrofit.Models.Orders.OrderInfoPriceModel;
import Retrofit.Models.Subscribes.SubscribeAndSelectedFormsModel;
import Retrofit.Models.Subscribes.SubscribesModel;

public class BasketPurchasePresenter extends BasketPurchaseModel implements IBasketPurchaseContract.BasketPurchaseContractPresenter {

    LoadingDataLayout loadingDataLayout;
    PopUpWindowMassage _popUpWindowMassage;
    ButtonSubmitData _buttonCheckCodeOff , _buttonGoToPayment;
    IntentBetweenActivity _intentBetweenActivity;

    String _codeOff;

    String _subscribeSlug;
    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public BasketPurchasePresenter(String subscribeSlug , Context context, Activity activity , FragmentManager fragmentManager, View checkNet , View layoutBtnCheckCodeOff, View layoutBtnGoToPayment) {
        super(context);
        this._subscribeSlug = subscribeSlug;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        loadingDataLayout=new LoadingDataLayout(context , checkNet);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);

        _buttonCheckCodeOff = new ButtonSubmitData(
                layoutBtnCheckCodeOff,
                context.getString(R.string.button_purchasePaymentActivity_basketPurchaseFragment_btnCheckCodeOff),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        checkCodeOff();
                    }
                });

        _buttonGoToPayment = new ButtonSubmitData(
                layoutBtnGoToPayment,
                context.getString(R.string.button_purchasePaymentActivity_basketPurchaseFragment_btnGoPayment),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _codeOff = _view.onGetInputCodeOff();
                        _view.goToPayment(subscribeSlug, _codeOff);
                    }
                });
    }

    @Override
    public void onAttach(IBasketPurchaseContract.BasketPurchaseContractView view) {
        this._view = view;
        getInfoSubscribe();
    }

    private void getInfoSubscribe() {
        if (_view != null){
            _view.loadingGetData();

            loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {

                    setOnGetSubscribeAndSelectedForms(_subscribeSlug, new OnGetSubscribeAndSelectedForms() {
                        @Override
                        public void onGetData(SubscribeAndSelectedFormsModel subscribeAndSelectedFormsModel) {
                            readyInfoSubscribe(subscribeAndSelectedFormsModel.getSubscribe());
                            readyRecyclerViewItemOrderSelectedInSusbscribe(subscribeAndSelectedFormsModel.getForms());

                            loadingDataLayout.finishLoadingData();
                            _view.finishLoadingData();
                        }

                        @Override
                        public void onGetError(String msg , boolean Unauthenticated) {
                            if (Unauthenticated){
                                _view.gotoLogin(msg);
                            }
                            else {
                                _popUpWindowMassage.showMassage(msg);
                                loadingDataLayout.showErrorLayout();
                            }
                            _view.finishLoadingData();
                        }
                    });

                }
            });
        }
    }

    private void readyInfoSubscribe(SubscribesModel subscribe) {
        if (_view != null){
            if (subscribe.getActive()){
                _view.goToSubscribeActivityWithErrorReasonSubscribeActive();
            }
            else {
                OrderInfoPriceModel infoPrice = new OrderInfoPriceModel();
                infoPrice.setEmptyBasket(false);
                infoPrice.setRealPrice(subscribe.getRealPrice());
                infoPrice.setRealPriceText(subscribe.getRealPriceText());
                infoPrice.setOffPrice(subscribe.getOffPrice());
                infoPrice.setOffPriceText(subscribe.getOffPriceText());
                infoPrice.setTotalPrice(subscribe.getTotalPrice());
                infoPrice.setTotalPriceText(subscribe.getTotalPriceText());

                InfoPriceBasketFragmentComponent infoPriceBasketFragmentComponent = new InfoPriceBasketFragmentComponent(_context , infoPrice);
                PublicCodeFragmentManager publicCodeFragmentManager_forInfoPrice = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_purchasePaymentActivity_basketPurchaseFragment_layoutInfoPrice);
                publicCodeFragmentManager_forInfoPrice.commitFragment(infoPriceBasketFragmentComponent );
            }
        }
    }

    private void readyRecyclerViewItemOrderSelectedInSusbscribe(List<FormModel> forms) {
        if (_view != null){
            boolean existForm = false;
            if (forms.size() > 0){
                existForm = true;
            }

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.HORIZONTAL , false);

            RecyclerViewItemFormSelectedInSubscribe recyclerViewItemFormSelectedInSubscribe = new RecyclerViewItemFormSelectedInSubscribe(_context, forms, new RecyclerViewItemFormSelectedInSubscribe.OnClickItemForm() {
                @Override
                public void onClickZoomForm(String formImageSrc) {
                    _intentBetweenActivity.goToUrl(formImageSrc);
                }
            });

            _view.onGetRecyclerViewItemForms(recyclerViewItemFormSelectedInSubscribe , linearLayoutManager , existForm);
        }
    }

    private void checkCodeOff() {
        if (_view != null){
            _buttonCheckCodeOff.showProgress();
            _codeOff = _view.onGetInputCodeOff();
            if (!_codeOff.equals("")){
                setOnCheckCodeOff(_subscribeSlug , _codeOff, new OnGetCheckCodeOff() {
                    @Override
                    public void onGetResultCheck(ResultCheckCodeOffModel resultCheckCodeOffModel) {
                        _buttonCheckCodeOff.showButton();

                        int backgroundColor = getBackgroundResultCheckCodeOff(resultCheckCodeOffModel.getStatus());

                        _view.onGetResultCheckCodeOff(backgroundColor , resultCheckCodeOffModel.getTitle());
                    }

                    @Override
                    public void onGetError(String msg , boolean Unauthenticated) {
                        if (Unauthenticated){
                            _view.gotoLogin(msg);
                        }
                        else {
                            _popUpWindowMassage.showMassage(msg);
                            _buttonCheckCodeOff.showButton();
                        }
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

    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }
}
