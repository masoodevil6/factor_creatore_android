package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Purchases.Fragments.ListPurchases;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading.RecyclerViewItemPurchaseClient;

import java.util.List;

import Retrofit.Models.PhoneStore.PhoneStorePurchaseModel;

public class ListPurchasesPresenter extends ListPurchasesModel implements IListPurchasesContract.ListPurchasePanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    CrazyLoading<PhoneStorePurchaseModel, RecyclerViewItemPurchaseClient> _crazyLoading;

    String _searchPurchaseResNum = "";
    Context _context;
    Activity _activity;
    View _checkNet;
    RecyclerView _recyclerView;
    public ListPurchasesPresenter(Context context , Activity activity, View checkNet , RecyclerView recyclerView) {
        super(context);

        this._context = context;
        this._activity = activity;
        this._checkNet = checkNet;
        this._recyclerView = recyclerView;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IListPurchasesContract.ListPurchasesPanelView view) {
        this._view = view;

        onGetListOrders();
    }

    private void onGetListOrders() {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            _crazyLoading = new CrazyLoading<PhoneStorePurchaseModel , RecyclerViewItemPurchaseClient>(_context, _checkNet, _recyclerView, linearLayoutManager,
                    new CrazyLoading.OnGetStatusLoading<PhoneStorePurchaseModel , RecyclerViewItemPurchaseClient>() {
                @Override
                public void onGetDataResponse(int page, IPublicCallBackResponse<PhoneStorePurchaseModel> publicCallBackResponse) {

                    setOnGetListPurchaseClient(_searchPurchaseResNum , page , publicCallBackResponse);
                }

                @Override
                public RecyclerViewItemPurchaseClient onReadyRecyclerViewItem(List<PhoneStorePurchaseModel> data) {
                    return readyRecyclerViewItemPurchaseClient(data);
                }

                @Override
                public void onGetError(String msgError) {
                    _popUpWindowMassage.showMassage(msgError);
                }

                @Override
                public void onGetStatusExistRecordForFirst(boolean statusExist) {
                    _view.stateShowExistItemPurchase(statusExist);
                }

                @Override
                public void onErrorUnauthenticated(String errorMsg) {
                    _view.clientIsUnauthenticatedApp(errorMsg);
                }
            });
        }
    }

    private RecyclerViewItemPurchaseClient readyRecyclerViewItemPurchaseClient(List<PhoneStorePurchaseModel> data) {
        if (_view != null){
            return new RecyclerViewItemPurchaseClient(_context, data, new RecyclerViewItemPurchaseClient.OnClickPurchase() {
                @Override
                public void onClickItemPurchase(String PurchaseResNum) {
                    _view.gotoInfoOrderSelected(PurchaseResNum);
                }
            });
        }
        return null;
    }


    @Override
    public void setItemsSearcher(String purchaseResNum) {
        if (_view != null){
            _view.startLoading();
            _searchPurchaseResNum = purchaseResNum;
            _crazyLoading.resetPagerRecyclerView();
            //onGetListOrders();
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }


}
