package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ArrayAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading.RecyclerViewItemOrderClient;

import java.util.List;

import Retrofit.Models.Orders.OrderModel;

public class ListOrderPresenter extends ListOrderModel implements IListOrderContract.ListOrderPanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    CrazyLoading<OrderModel, RecyclerViewItemOrderClient> _crazyLoading;

    String _searchOrderResNum = "";
    int _searchIsFinish = -1;

    Context _context;
    Activity _activity;
    View _checkNet;
    RecyclerView _recyclerView;
    public ListOrderPresenter(Context context , Activity activity, View checkNet , RecyclerView recyclerView) {
        super(context);
        this._context = context;
        this._activity = activity;
        this._checkNet = checkNet;
        this._recyclerView = recyclerView;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IListOrderContract.ListOrderPanelView view) {
        this._view = view;

        readyItemsSpinnerIsFinish();

        onGetListOrders();
    }

    private void readyItemsSpinnerIsFinish() {
        if (_view != null){
            ArrayAdapter arrayAdapter = new ArrayAdapter(_context , android.R.layout.simple_spinner_item , ListIsFinishSearchTitles);
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            _view.readyItemsSpinnerIsFinish(arrayAdapter);
        }
    }

    private void onGetListOrders() {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            _crazyLoading = new CrazyLoading<OrderModel , RecyclerViewItemOrderClient>(_context, _checkNet, _recyclerView, linearLayoutManager,
                    new CrazyLoading.OnGetStatusLoading<OrderModel , RecyclerViewItemOrderClient>() {
                @Override
                public void onGetDataResponse(int page, IPublicCallBackResponse<OrderModel> publicCallBackResponse) {

                    setOnGetListOrdersClient(_searchOrderResNum , _searchIsFinish , page , publicCallBackResponse);
                }

                @Override
                public RecyclerViewItemOrderClient onReadyRecyclerViewItem(List<OrderModel> data) {
                    return readyRecyclerViewItemOrderClient(data);
                }

                @Override
                public void onGetError(String msgError) {
                    _popUpWindowMassage.showMassage(msgError);
                }

                @Override
                public void onGetStatusExistRecordForFirst(boolean statusExist) {
                    _view.stateShowExistItemOrder(statusExist);
                }

                @Override
                public void onErrorUnauthenticated(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.clientIsUnauthenticatedApp();
                }
            });
        }
    }

    private RecyclerViewItemOrderClient readyRecyclerViewItemOrderClient(List<OrderModel> data) {
        if (_view != null){
            return new RecyclerViewItemOrderClient(_context, data, new RecyclerViewItemOrderClient.OnClickOrder() {
                @Override
                public void onClickItemOrder(String orderResNum) {
                    _view.gotoInfoOrderSelected(orderResNum);
                }
            });
        }
        return null;
    }


    @Override
    public void setItemsSearcher(String OrderResNum, String isFinish) {
        if (_view != null){
            _view.startLoading();
            _searchOrderResNum = OrderResNum;
            _searchIsFinish = getItemIdIsFinishedSearchOrder(isFinish);
            _crazyLoading.resetPagerRecyclerView();
            //onGetListOrders();
        }
    }




    @Override
    public void onDetach() {
        if (_view != null){
            this._view =null;
        }
    }


}
