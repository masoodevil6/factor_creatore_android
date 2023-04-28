package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;

import java.util.ArrayList;
import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiClientMessageRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Tickets.TicketModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MessagesPanelModel extends BaseModel {

    IMessagesPanelContract.MessagesPanelView _view;

    IApiClientMessageRequest _apiClientMessageRequest;

    Context _context;
    public MessagesPanelModel(Context context) {
        super(context);
        this._context = context;

        _apiClientMessageRequest = NetworkContext.ApiClientMessageRequest(context);
    }

    protected void setOnGetListMessagesClient(int page , IPublicCallBackResponse publicCallBackResponse){
        if (Helpers.isInternetConnection(_context)){
            _apiClientMessageRequest.getListMessage(page).enqueue(new Callback<ListResultRequestModel<MessageModel>>() {
                @Override
                public void onResponse(Call<ListResultRequestModel<MessageModel>> call, Response<ListResultRequestModel<MessageModel>> response) {

                    if (response.code() == 200 && _view != null){
                        if (response.body() != null){
                            ListResultRequestModel<MessageModel> data = response.body();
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
                public void onFailure(Call<ListResultRequestModel<MessageModel>> call, Throwable t) {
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
