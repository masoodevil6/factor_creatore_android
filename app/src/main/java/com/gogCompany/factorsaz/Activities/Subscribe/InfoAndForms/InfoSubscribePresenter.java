package com.gogCompany.factorsaz.Activities.Subscribe.InfoAndForms;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemForm;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribe;

import java.util.List;

import Public.Variables;
import Retrofit.Models.Subscribes.SubscribesModel;

public class InfoSubscribePresenter extends InfoSubscribeModel implements IInfoSubscribeContract.InfoSubscribePresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    CrazyLoading<RecyclerViewItemForm> crazyLoading;

    Context _context;
    Activity _activity;
    String  _subscribeSlug;
    RecyclerView _listForms;
    View _checkNet;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoSubscribePresenter(Context context , Activity activity , String subscribeSlug , RecyclerView listForms , View checkNet) {
        super(context);
        _context = context;
        _activity = activity;
        _subscribeSlug = subscribeSlug;
        _listForms = listForms;
        _checkNet = checkNet;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
    }

    @Override
    public void onAttach(IInfoSubscribeContract.InfoSubscribeView view) {
        this._view = view;

        if (!_subscribeSlug.equals("")){
            getDataSubscribeInfo();
        }
        else {
            getListFormsInSubscribe(true);
        }
    }


    private void getDataSubscribeInfo(){
        if (_view != null){
            _view.startLoadingFormInfoSubscribe();
            setOnGetSubscribe(_subscribeSlug, new OnGetSubscribe() {
                @Override
                public void onGetInfoSubscribe(SubscribesModel subscribe) {
                    _view.onGetDataSubscribe(
                            subscribe.getTitle() , subscribe.getDescriptionHtml() , subscribe.getDurationText() ,
                            subscribe.getOffPrice() , subscribe.getRealPriceText() , subscribe.getTotalPriceText() ,
                            subscribe.getActive() /*, subscribe.isExistInBasket()*/
                    );
                    _view.finishLoadingFormInfoSubscribe();
                    getListFormsInSubscribe(false);
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.hideFormInfoSubscribe();
                    getListFormsInSubscribe(false);
                }
            });
        }
    }


    private void getListFormsInSubscribe(boolean hideSectionOutFromFreeForms) {
        if (_view != null){
            if (hideSectionOutFromFreeForms){
                _view.hideSectionOutFromFreeForms();
            }

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            crazyLoading = new CrazyLoading<RecyclerViewItemForm>(_context, _checkNet, _listForms, linearLayoutManager,
                    new CrazyLoading.OnGetStatusLoading<RecyclerViewItemForm>() {
                        @Override
                        public void onGetDataResponse(int page, IPublicCallBackResponse publicCallBackResponse) {
                            setOnGetMoreFormLoading(_subscribeSlug , page , publicCallBackResponse);

                        }

                        @Override
                        public RecyclerViewItemForm onReadyRecyclerViewItem(List data) {
                            _view.finishLoadingFirstForms();
                            return readyRecyclerViewItemForm(data);
                        }

                        @Override
                        public void onGetError(String msgError) {
                            _popUpWindowMassage.showMassage(msgError);
                            _view.finishLoadingFirstForms();
                        }

                        @Override
                        public void onGetStatusExistRecordForFirst(boolean statusExist) {
                        }

                        @Override
                        public void onErrorUnauthenticated(String errorMsg) {

                        }
                    });
        }
    }

    public RecyclerViewItemForm readyRecyclerViewItemForm(List data){
        if (_view != null){
            return  new RecyclerViewItemForm(_context, data, new RecyclerViewItemForm.OnClickItemForm() {
                @Override
                public void onClickNewFactor(long formId) {
                    _intentBetweenActivity.goToAddFactorActivityForResult(0 , formId , _activity);
                }

                @Override
                public void onClickZoomForm(String formImageSrc) {
                    _intentBetweenActivity.goToUrl(formImageSrc);
                }
            });
        }
        return null;
    }



    /*@Override
    public void addToBasket() {
        _view.startLoadingFormInfoSubscribe();
        setAddToOrderBasket(_subscribeSlug, new OnAddToOrderBasket() {
            @Override
            public void onSuccess() {
                _view.showBtnGoToBasket();
                _view.finishLoadingFormInfoSubscribe();
            }

            @Override
            public void onError(String errorMsg) {
                _popUpWindowMassage.showMassage(errorMsg);
                _view.finishLoadingFormInfoSubscribe();
            }
        });

    }*/

    /*@Override
    public void goToBaskets() {
        _intentBetweenActivity.goToHomeActivityInBasketFragment();
    }*/

    @Override
    public void goToPaymentPurchase() {
        if (_view != null){
            _intentBetweenActivity.goToPaymentPurchaseActivity(_subscribeSlug);
        }
    }

    @Override
    public void getResultNewFactorActivity(int requestCode, int resultCode, @Nullable Intent data) {
        if (_view != null){
            if (requestCode == Variables.REQUEST_CODE_ADD_FACTOR_ACTIVITY && resultCode == Activity.RESULT_OK){
                _intentBetweenActivity.goToAddFactorActivityForResult(data.getExtras().getLong("factorId") , 0 , _activity);
            }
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
            _view = null;
        }
    }


}
