package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Info;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Comments.Add.AddCommentModel;
import com.gogCompany.factorsaz.Core.BaseModel;

import java.util.List;

import Public.Helpers;
import Retrofit.APIs.IApiClientRequest;
import Retrofit.APIs.IApiTicketRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Tickets.InfoTicketModel;
import Retrofit.Models.Tickets.TicketModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InfoTicketPanelModel extends BaseModel {

    IInfoTicketPanelContract.InfoTicketPanelView _view;

    IApiTicketRequest _apiTicketRequest;

    Context _context;
    public InfoTicketPanelModel(Context context) {
        super(context);
        _context = context;

        _apiTicketRequest = NetworkContext.ApiTicketRequest(context);
    }




    protected void setOnGetInfoTicketClient(long ticketFolderId , OnGetInfoTicketClient onGetInfoTicketClient){
        if (Helpers.isInternetConnection(_context)){
            _apiTicketRequest.infoTicketSelected(ticketFolderId).enqueue(new Callback<InfoTicketModel>() {
                @Override
                public void onResponse(Call<InfoTicketModel> call, Response<InfoTicketModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetInfoTicketClient.onGetInfoTicket(response.body() );
                        }
                        else if (response.code() == 401){
                            onGetInfoTicketClient.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<InfoTicketModel> call, Throwable t) {
                    if (_view != null){
                        onGetInfoTicketClient.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetInfoTicketClient.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }

    }



    //---------------------------------
    public interface OnGetInfoTicketClient {
        void onGetInfoTicket(InfoTicketModel infoTicket);
        void onError(String errorMsg , boolean Unauthenticated);
    }

}
