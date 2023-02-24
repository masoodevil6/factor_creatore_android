package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets;

import android.content.Context;

import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiTicketRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Tickets.TicketModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TicketPanelModel extends BaseModel {

    ITicketPanelContract.TicketPanelView _view;

    IApiTicketRequest _apiTicketRequest;

    Context _context;
    public TicketPanelModel(Context context) {
        super(context);
        _context = context;

        _apiTicketRequest = NetworkContext.ApiTicketRequest(context);
    }


    protected void setOnGetListTicketsClient(OnGetListTicketsClient onGetListTicketsClient){
        if (Helpers.isInternetConnection(_context)){
            _apiTicketRequest.listTickets().enqueue(new Callback<List<TicketModel>>() {
                @Override
                public void onResponse(Call<List<TicketModel>> call, Response<List<TicketModel>> response) {
                    if (response.code() == 200 && _view != null){
                        onGetListTicketsClient.onGetListTickets(response.body() );
                    }
                    else if (response.code() == 401){
                        exitFromPanelClient();
                        if (_view != null){
                            onGetListTicketsClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<List<TicketModel>> call, Throwable t) {
                    if (_view != null){
                        onGetListTicketsClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetListTicketsClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }

    public interface OnGetListTicketsClient {
        void onGetListTickets(List<TicketModel> listTickets);
        void onError(String errorMsg , boolean Unauthenticated);
    }
}
