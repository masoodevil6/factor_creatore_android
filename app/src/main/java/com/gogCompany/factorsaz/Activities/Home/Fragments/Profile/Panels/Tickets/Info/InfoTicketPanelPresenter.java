package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.Info;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemTicketAnswerClient;

import java.util.List;

import Public.Helpers;
import Retrofit.Models.Tickets.InfoTicketModel;
import Retrofit.Models.Tickets.TicketModel;

public class InfoTicketPanelPresenter extends InfoTicketPanelModel implements IInfoTicketPanelContract.InfoTicketPanelPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    LoadingDataLayout _loadingDataLayout;

    Context _context;
    Activity _activity;
    long _ticketFolderId;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public InfoTicketPanelPresenter(Context context , Activity activity , View checkNet , long ticketFolderId) {
        super(context);
        _context = context;
        _activity = activity;
        _ticketFolderId = ticketFolderId;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _loadingDataLayout=new LoadingDataLayout(context , checkNet);
    }

    @Override
    public void onAttach(IInfoTicketPanelContract.InfoTicketPanelView view) {
        _view = view;

        _loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getDataInfoTicket();
            }
        });
    }

    @Override
    public void getDataInfoTicket() {
        if (_view != null){
            setOnGetInfoTicketClient(_ticketFolderId, new OnGetInfoTicketClient() {
                @Override
                public void onGetInfoTicket(InfoTicketModel infoTicket) {
                    readyDataParentTicket(infoTicket.getParent());
                    readyRecyclerViewItemAnswerTicket(infoTicket.getChildren());
                    _loadingDataLayout.finishLoadingData();
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(_context.getString(R.string.Errors_notNotLoginForCreateFactor) , _activity);
                    }
                    _loadingDataLayout.showErrorLayout();
                }
            });
        }
    }


    private void readyDataParentTicket(TicketModel ticketParent) {
        if (_view != null){
            int colorSelected = _context.getResources().getColor(R.color.red_danger);
            if (ticketParent.getStatus_id() == 1){
                colorSelected = _context.getResources().getColor(R.color.green_success);
            }

            boolean status = false;
            if (ticketParent.getStatus_id() == 1){
                status = true;
            }

            _view.onGetDataParentTicket(ticketParent.getTitle() , "[ " + ticketParent.getCategory()+ " ]" , ticketParent.getCreatedAt(), status , colorSelected , ticketParent.getStatusTitle() , ticketParent.getText());
        }
    }


    private void readyRecyclerViewItemAnswerTicket(List<TicketModel> ticketAnswers) {
        if (_view != null){
            boolean existAnswer = false;
            if (ticketAnswers.size() > 0){
                existAnswer = true;
            }

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemTicketAnswerClient recyclerViewItemTicketAnswerClient = new RecyclerViewItemTicketAnswerClient(_context , ticketAnswers);
            _view.onGetListAnswersTicket(recyclerViewItemTicketAnswerClient , linearLayoutManager , existAnswer);
        }
    }


    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }


    @Override
    public void goToAddTicket() {
        if (_view != null){
            _intentBetweenActivity.goToAddTicketActivity(_ticketFolderId);
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
