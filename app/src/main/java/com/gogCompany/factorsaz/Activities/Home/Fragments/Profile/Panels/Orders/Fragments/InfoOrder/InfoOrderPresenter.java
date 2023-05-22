package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.InfoOrder;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoCodeOffFragmentComponent;
import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoPaymentFragmentComponent;
import com.gogCompany.factorsaz.FragmentComponent.InfoOrder.InfoPriceBasketFragmentComponent;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemBasket;

import java.util.List;

import Retrofit.Models.Banks.BankPaymentModel;
import Retrofit.Models.Orders.OrderBasketModel;
import Retrofit.Models.Orders.OrderInfoPriceModel;
import Retrofit.Models.Orders.ResultInfoOrderModel;

public class InfoOrderPresenter extends InfoOrderModel implements IInfoOrderContract.InfoOrderPanelPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    LoadingDataLayout _loadingDataLayout;
    PublicCodeFragmentManager _publicCodeFragmentManager;

    String _orderResNum;
    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoOrderPresenter(String orderResNum , Context context , Activity activity , FragmentManager fragmentManager, View checkNet) {
        super(context);
        this._orderResNum = orderResNum;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _loadingDataLayout=new LoadingDataLayout(context , checkNet);
    }

    @Override
    public void onAttach(IInfoOrderContract.InfoOrderPanelView view) {
        this._view = view;

        getInfoOrderSelected();
    }

    private void getInfoOrderSelected() {
        if (_view != null){
            _view.startLoading();
            _loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetInfoOrder(_orderResNum, new OnGetInfoOrder() {
                        @Override
                        public void onGetListSubscribes(ResultInfoOrderModel infoOrderModel) {
                            readyListBasketsInOrder(infoOrderModel.getListBasket());
                            readyInfoCodeOffFragmentComponent(infoOrderModel.getCodeOff() , infoOrderModel.getCodeOffPriceTextPass());
                            readyInfoPriceBasketFragmentComponent(infoOrderModel.getInfoPrice());
                            readyInfoPaymentFragmentComponent(infoOrderModel.getInfoPayment());
                            _loadingDataLayout.finishLoadingData();
                            _view.endLoading();
                        }

                        @Override
                        public void onError(String errorMsg, boolean Unauthenticated) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            if (Unauthenticated){
                                _view.clientIsUnauthenticatedApp();
                            }
                            _loadingDataLayout.showErrorLayout();
                        }

                        @Override
                        public void notExistOrderError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _view.notExistOrderSelected();
                            _loadingDataLayout.showErrorLayout();
                        }
                    });
                }
            });
        }
    }

    private void readyListBasketsInOrder(List<OrderBasketModel> listBasket){
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemBasket recyclerViewItemBasket = new RecyclerViewItemBasket(_context, listBasket);
            _view.onGetListBasket(recyclerViewItemBasket , linearLayoutManager);
        }
    }

    private void readyInfoCodeOffFragmentComponent(String codeOff , String codeOffPrice){
        if (_view != null){
            InfoCodeOffFragmentComponent infoCodeOffFragmentComponent = new InfoCodeOffFragmentComponent(_context , codeOff , codeOffPrice);
            PublicCodeFragmentManager publicCodeFragmentManager_forCodeOff = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_infoOrderPanelFragment_layoutInfoCodeOff);
            publicCodeFragmentManager_forCodeOff.commitFragment(infoCodeOffFragmentComponent );
        }
    }

    private void readyInfoPriceBasketFragmentComponent(OrderInfoPriceModel infoPrice){
        if (_view != null){
            InfoPriceBasketFragmentComponent infoPriceBasketFragmentComponent = new InfoPriceBasketFragmentComponent(_context , infoPrice);
            PublicCodeFragmentManager publicCodeFragmentManager_forInfoPrice = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_infoOrderPanelFragment_layoutInfoPrice);
            publicCodeFragmentManager_forInfoPrice.commitFragment(infoPriceBasketFragmentComponent );
        }
    }

    private void readyInfoPaymentFragmentComponent(BankPaymentModel infoPayment){
        if (_view != null){
            InfoPaymentFragmentComponent infoPaymentFragmentComponent = new InfoPaymentFragmentComponent(_context , infoPayment);
            PublicCodeFragmentManager publicCodeFragmentManager_forInfoPayment = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_infoOrderPanelFragment_layoutInfoSuccessPayment);
            publicCodeFragmentManager_forInfoPayment.commitFragment(infoPaymentFragmentComponent );
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }
}
