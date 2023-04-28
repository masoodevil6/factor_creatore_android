package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Orders.Fragments.ListOrders;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiClientOrderRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Orders.ItemIsFinishSearchModel;
import Retrofit.Models.Orders.OrderModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListOrderModel extends BaseModel {

    protected List<ItemIsFinishSearchModel> itemIsFinishSearchModels= new ArrayList<>();
    protected List<String> ListIsFinishSearchTitles= new ArrayList<>();


    IListOrderContract.ListOrderPanelView _view;
    IApiClientOrderRequest _apiClientOrderRequest;


    Context _context;
    public ListOrderModel(Context context) {
        super(context);
        this._context = context;

        readyItemsIsFinish();

        _apiClientOrderRequest = NetworkContext.ApiClientOrderRequest(context);
    }


    private void readyItemsIsFinish(){

        String titleFinish_one = "همه";
        ItemIsFinishSearchModel itemIsFinishSearchModel_one = new ItemIsFinishSearchModel();
        itemIsFinishSearchModel_one.setIsFinish(-1);
        itemIsFinishSearchModel_one.setTitleFinish(titleFinish_one);
        ListIsFinishSearchTitles.add(titleFinish_one);
        itemIsFinishSearchModels.add(itemIsFinishSearchModel_one);

        String titleFinish_two = "ناتمام";
        ItemIsFinishSearchModel itemIsFinishSearchModel_two = new ItemIsFinishSearchModel();
        itemIsFinishSearchModel_two.setIsFinish(0);
        itemIsFinishSearchModel_two.setTitleFinish(titleFinish_two);
        ListIsFinishSearchTitles.add(titleFinish_two);
        itemIsFinishSearchModels.add(itemIsFinishSearchModel_two);

        String titleFinish_three = "پایان یافته";
        ItemIsFinishSearchModel itemIsFinishSearchModel_three = new ItemIsFinishSearchModel();
        itemIsFinishSearchModel_three.setIsFinish(1);
        itemIsFinishSearchModel_three.setTitleFinish(titleFinish_three);
        ListIsFinishSearchTitles.add(titleFinish_three);
        itemIsFinishSearchModels.add(itemIsFinishSearchModel_three);
    }

    protected int getItemIdIsFinishedSearchOrder(String isFinishTitle){
        for (ItemIsFinishSearchModel itemIsFinishSearchModel: itemIsFinishSearchModels) {
            if (isFinishTitle.equals(itemIsFinishSearchModel.getTitleFinish())){
                return itemIsFinishSearchModel.getIsFinish();
            }
        }
        return -1;
    }




    protected void setOnGetListOrdersClient(String resNumSearch , int isFinishSearch ,int page , IPublicCallBackResponse publicCallBackResponse){
        if (Helpers.isInternetConnection(_context)){
            _apiClientOrderRequest.getListOrder(page , resNumSearch , isFinishSearch).enqueue(new Callback<ListResultRequestModel<OrderModel>>() {
                @Override
                public void onResponse(Call<ListResultRequestModel<OrderModel>> call, Response<ListResultRequestModel<OrderModel>> response) {
                    if (response.code() == 200 && _view != null){
                        if (response.body() != null){
                            ListResultRequestModel<OrderModel> data = response.body();
                            publicCallBackResponse.onGetData(data.getData() , data.isExistNextPage());
                        }
                        else {
                            publicCallBackResponse.onGetData(new ArrayList<>(), false);
                        }
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            publicCallBackResponse.onErrorUnauthenticated(Helpers.getUnauthenticatedResponse(_context));
                        }
                    }
                }

                @Override
                public void onFailure(Call<ListResultRequestModel<OrderModel>> call, Throwable t) {
                    if (_view != null){
                        publicCallBackResponse.onGetError(Helpers.getPublicErrorResponse(_context) );
                    }
                }
            });
        }
        else {
            if (_view != null){
                publicCallBackResponse.onGetError(Helpers.getPublicErrorNotExistInternet(_context));
            }
        }
    }
}
