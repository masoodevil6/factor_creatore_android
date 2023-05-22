package com.gogCompany.factorsaz.Activities.Home.Fragments.Basket;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Image.ImageFactorModel;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Online.OnlineFactorModel;
import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoPriceBasketFragmentComponent;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemBasket;

import java.util.List;

import Retrofit.Models.FactorAndProduct.UserFactorModel;
import Retrofit.Models.Orders.ResultListBasketModel;

public class BasketPresenter extends BasketModel implements IBasketContract.BasketContractPresenter {

    IntentBetweenActivity _intentBetweenActivity;
    PopUpWindowMassage _popUpWindowMassage;
    ButtonSubmitData _buttonGoToPayment;
    LoadingDataLayout loadingDataLayout;
    DialogConfirmDelete _dialogConfirmDelete;

    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    View _checkNet;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public BasketPresenter(Context context, Activity activity , FragmentManager fragmentManager , View checkNet, View layoutBtnGoToPayment){
        super(context);
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;
        this._checkNet = checkNet;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);

        _buttonGoToPayment = new ButtonSubmitData(
                layoutBtnGoToPayment,
                context.getString(R.string.button_homeActivity_btnPayment),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        CheckForGoToPaymentBasket();
                    }
                });

        _dialogConfirmDelete = new DialogConfirmDelete(context);
        loadingDataLayout=new LoadingDataLayout(context , _checkNet);
    }




    @Override
    public void onAttach(IBasketContract.BasketContractView view) {
        _view = view;

        getListBasketClient();
    }

    @Override
    public void getListBasketClient() {
        if (_view != null){
            _view.loadingGetData();

            loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetListBasketClient(new OnGetListBasketClient() {
                        @Override
                        public void onGetBasket(ResultListBasketModel resultListBasketModel) {
                            readyRecyclerViewItemBasket(resultListBasketModel);
                            loadingDataLayout.finishLoadingData();
                            _view.finishLoadingData();
                        }

                        @Override
                        public void onError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _view.finishLoadingData();
                            loadingDataLayout.showErrorLayout();
                        }
                    });
                }
            });
        }
    }

    private void readyRecyclerViewItemBasket(ResultListBasketModel resultListBasketModel) {
        if (_view != null){
            boolean existBaskets = !resultListBasketModel.getInfoPrice().isEmptyBasket();

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            RecyclerViewItemBasket recyclerViewItemBasket = new RecyclerViewItemBasket(_context, resultListBasketModel.getListBasket() , new RecyclerViewItemBasket.OnClickItemBasket() {
                @Override
                public void onClickDelete(long itemBasketId) {

                    _dialogConfirmDelete.show( new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                        @Override
                        public void doDelete() {
                            _dialogConfirmDelete.ShowLoadingDialog();
                            onDeleteItemBasket(itemBasketId);
                        }
                    });

                }
            });

            _view.onGetListBasket(recyclerViewItemBasket , linearLayoutManager , existBaskets);


            InfoPriceBasketFragmentComponent infoPriceBasketFragmentComponent = new InfoPriceBasketFragmentComponent(_context , resultListBasketModel.getInfoPrice());
            PublicCodeFragmentManager publicCodeFragmentManager_forInfoPrice = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_basketFragmentHome_layoutInfoPrice);
            publicCodeFragmentManager_forInfoPrice.commitFragment(infoPriceBasketFragmentComponent );

        }
    }


    private void onDeleteItemBasket(long itemBasketId){
        if (_view != null){
            _view.loadingGetData();

            setOnDeleteItemBasketClient(itemBasketId, new OnGetListBasketClient() {
                @Override
                public void onGetBasket(ResultListBasketModel resultListBasketModel) {
                    readyRecyclerViewItemBasket(resultListBasketModel);
                    loadingDataLayout.finishLoadingData();
                    _view.finishLoadingData();
                    _dialogConfirmDelete.ShowButtonDialog();
                    _dialogConfirmDelete.DismisDialog();
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _dialogConfirmDelete.ShowButtonDialog();
                    _view.finishLoadingData();
                    loadingDataLayout.showErrorLayout();
                }
            });
        }
    }


    private void CheckForGoToPaymentBasket() {
        if (_view != null){
            _buttonGoToPayment.showProgress();

            setOnCheckLoginClient(new OnCheckLoginClient() {

                @Override
                public void onLoginSuccessClient() {
                    _buttonGoToPayment.showButton();
                    _intentBetweenActivity.goToPaymentActivity(_activity);
                }

                @Override
                public void onLoginFailedClient(String msg) {
                    _view.clientNotLogin(msg);
                    _buttonGoToPayment.showButton();
                }

                @Override
                public void onGetError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _buttonGoToPayment.showButton();
                }
            });
        }
    }


    @Override
    public void GoToListSubscribeLayout() {
        if (_view != null){
            _intentBetweenActivity.goToListSubscribesActivity();
        }
    }





    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
