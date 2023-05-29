package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Add;

import android.content.Context;

import com.gogCompany.factorsaz.Activities.Comments.Add.AddCommentModel;
import com.gogCompany.factorsaz.Core.BaseModel;
import com.gogCompany.factorsaz.R;

import Public.Helpers;
import Retrofit.APIs.IApiClientRequest;
import Retrofit.APIs.IApiTicketRequest;
import Retrofit.Context.NetworkContext;
import Retrofit.Models.Tickets.DataTicketModel;
import Retrofit.Models.Tickets.InfoTicketModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddTicketPanelModel extends BaseModel {

    IAddTicketPanelContract.AddTicketPanelView _view;

    IApiTicketRequest _apiTicketRequest;
    Context _context;
    public AddTicketPanelModel(Context context) {
        super(context);
        _context = context;

        _apiTicketRequest = NetworkContext.ApiTicketRequest(context);
    }


    protected void setOnGetFormTicket(long ticketFolderId , OnGetFormTicket onGetFormTicket){
        if (Helpers.isInternetConnection(_context)){
            _apiTicketRequest.formSend(ticketFolderId).enqueue(new Callback<DataTicketModel>() {
                @Override
                public void onResponse(Call<DataTicketModel> call, Response<DataTicketModel> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            onGetFormTicket.onGetSuccess(response.body());
                        }
                        else if (response.code() == 401){
                            onGetFormTicket.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<DataTicketModel> call, Throwable t) {
                    if (_view != null){
                        onGetFormTicket.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onGetFormTicket.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }


    protected void setOnSendNewTicket(long ticketCategoryId ,  long ticketFolderId ,  String title  , String text  , OnSendNewTicket onSendNewTicket){
        if (Helpers.isInternetConnection(_context)){
            _apiTicketRequest.sendTicket(ticketCategoryId , ticketFolderId , title , text).enqueue(new Callback<Integer>() {
                @Override
                public void onResponse(Call<Integer> call, Response<Integer> response) {
                    if (_view != null){
                        if (response.code() == 200){
                            boolean statusSend = false;
                            if (response.body() == 1){
                                statusSend = true;
                            }

                            if (statusSend){
                                onSendNewTicket.onSend( _context.getString(R.string.Messages_titleSendSuccessTicket) , statusSend );
                            }
                            else {
                                onSendNewTicket.onSend( _context.getString(R.string.Errors_getErrorInResponse) , statusSend );
                            }
                        }
                        else if (response.code() == 401){
                            onSendNewTicket.onError(Helpers.getUnauthenticatedResponse(_context) , true);
                        }
                    }
                }

                @Override
                public void onFailure(Call<Integer> call, Throwable t) {
                    if (_view != null){
                        onSendNewTicket.onError(Helpers.getPublicErrorResponse(_context) , false );
                    }
                }
            });
        }
        else {
            if (_view != null){
                onSendNewTicket.onError(Helpers.getPublicErrorNotExistInternet(_context) , false);
            }
        }
    }




    public interface OnGetFormTicket {
        void onGetSuccess(DataTicketModel formTicket);
        void onError(String errorMsg , boolean Unauthenticated);
    }

    public interface OnSendNewTicket {
        void onSend(String msg , boolean statusSend);
        void onError(String errorMsg , boolean Unauthenticated);
    }
}
