package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.InfoPurchase;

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
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemBasket;

import java.util.ArrayList;
import java.util.List;

import Retrofit.Models.Orders.OrderBasketModel;
import Retrofit.Models.Orders.OrderInfoPriceModel;
import Retrofit.Models.Orders.ResultInfoOrderModel;
import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;

public class InfoPurchasePresenter extends InfoPurchaseModel implements IInfoPurchaseContract.InfoPurchasePanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    LoadingDataLayout _loadingDataLayout;


    String _purchaseResNum;
    Context _context;
    Activity _activity;
    FragmentManager _fragmentManager;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoPurchasePresenter(String purchaseResNum , Context context , Activity activity , FragmentManager fragmentManager, View checkNet) {
        super(context);
        this._purchaseResNum = purchaseResNum;
        this._context = context;
        this._activity = activity;
        this._fragmentManager = fragmentManager;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _loadingDataLayout=new LoadingDataLayout(context , checkNet);
    }


    @Override
    public void onAttach(IInfoPurchaseContract.InfoPurchasePanelView view) {
        this._view = view;

        getInfoPurchaseSelected();
    }

    private void getInfoPurchaseSelected() {
        if (_view != null){
            _view.startLoading();
            _loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetInfoPurchase(_purchaseResNum, new OnGetInfoPurchase() {
                        @Override
                        public void onGetInfoPurchase(PhoneStorePurchaseModel phoneStorePurchaseModel) {
                            readyListBasketsInPurchase(phoneStorePurchaseModel.getBasketInfo());
                            readyInfoCodeOffFragmentComponent(phoneStorePurchaseModel.getCodeOff() , phoneStorePurchaseModel.getOffPrice());
                            readyInfoPriceBasketFragmentComponent(phoneStorePurchaseModel);
                            readyInfoPaymentFragmentComponent(phoneStorePurchaseModel);
                            _loadingDataLayout.finishLoadingData();
                            _view.endLoading();
                        }

                        @Override
                        public void onError(String errorMsg, boolean Unauthenticated) {
                            if (Unauthenticated){
                                _view.clientIsUnauthenticatedApp(errorMsg);
                            }
                            else {
                                _popUpWindowMassage.showMassage(errorMsg);
                            }
                            _loadingDataLayout.showErrorLayout();
                        }

                        @Override
                        public void notExistOrderError(String errorMsg) {
                            _popUpWindowMassage.showMassage(errorMsg);
                            _view.notExistPurchaseSelected();
                            _loadingDataLayout.showErrorLayout();
                        }
                    });
                }
            });
        }
    }



    private void readyListBasketsInPurchase(OrderBasketModel orderBasketModel) {
        if (_view != null){
            List<OrderBasketModel> listBasket = new ArrayList<>();
            listBasket.add(orderBasketModel);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemBasket recyclerViewItemBasket = new RecyclerViewItemBasket(_context, listBasket);
            _view.onGetListBasket(recyclerViewItemBasket , linearLayoutManager);
        }
    }

    private void readyInfoCodeOffFragmentComponent(String codeOff, String offPrice) {
        if (_view != null){
            InfoCodeOffFragmentComponent infoCodeOffFragmentComponent = new InfoCodeOffFragmentComponent(_context , codeOff , offPrice);
            PublicCodeFragmentManager publicCodeFragmentManager_forCodeOff = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_infoPurchasePanelFragment_layoutInfoCodeOff);
            publicCodeFragmentManager_forCodeOff.commitFragment(infoCodeOffFragmentComponent );
        }
    }

    private void readyInfoPriceBasketFragmentComponent(PhoneStorePurchaseModel phoneStorePurchaseModel) {
        if (_view != null){
            OrderInfoPriceModel orderInfoPriceModel = new OrderInfoPriceModel();

            orderInfoPriceModel.setOffPrice(phoneStorePurchaseModel.getOffPriceInt());
            orderInfoPriceModel.setOffPriceText(phoneStorePurchaseModel.getOffPrice());

            orderInfoPriceModel.setRealPrice(phoneStorePurchaseModel.getRealPriceInt());
            orderInfoPriceModel.setRealPriceText(phoneStorePurchaseModel.getRealPrice());

            orderInfoPriceModel.setTotalPrice(phoneStorePurchaseModel.getTotalPriceInt());
            orderInfoPriceModel.setTotalPriceText(phoneStorePurchaseModel.getTotalPrice());

            if (phoneStorePurchaseModel.getBasketInfo() != null){
                orderInfoPriceModel.setEmptyBasket(false);
            }

            InfoPriceBasketFragmentComponent infoPriceBasketFragmentComponent = new InfoPriceBasketFragmentComponent(_context , orderInfoPriceModel);
            PublicCodeFragmentManager publicCodeFragmentManager_forInfoPrice = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_infoPurchasePanelFragment_layoutInfoPrice);
            publicCodeFragmentManager_forInfoPrice.commitFragment(infoPriceBasketFragmentComponent );

        }
    }


    private void readyInfoPaymentFragmentComponent(PhoneStorePurchaseModel phoneStorePurchaseModel) {
        if (_view != null){
            InfoPaymentFragmentComponent infoPaymentFragmentComponent = new InfoPaymentFragmentComponent(_context , phoneStorePurchaseModel);
            PublicCodeFragmentManager publicCodeFragmentManager_forInfoPayment = new PublicCodeFragmentManager(_fragmentManager , R.id.frameLayout_infoPurchasePanelFragment_layoutInfoSuccessPayment);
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
