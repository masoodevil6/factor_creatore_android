package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemTicketClient;

import java.util.List;

import Retrofit.Models.Tickets.TicketModel;

public class TicketPanelPresenter extends TicketPanelModel implements ITicketPanelContract.TicketPanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    LoadingDataLayout _loadingDataLayout;

    Context _context;
    Activity _activity;
    View _checkNet;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public TicketPanelPresenter(Context context , Activity activity , View checkNet) {
        super(context);
        _context = context;
        _activity = activity;
        _checkNet = checkNet;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _loadingDataLayout=new LoadingDataLayout(context , _checkNet);
    }

    @Override
    public void onAttach(ITicketPanelContract.TicketPanelView view) {
        _view = view;

        onGetListTickets();
    }

    private void onGetListTickets() {
        if (_view != null){
            _loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetListTicketsClient(new OnGetListTicketsClient() {
                        @Override
                        public void onGetListTickets(List<TicketModel> listTickets) {
                            readyRecyclerViewItemTicketActive(listTickets);
                            _loadingDataLayout.finishLoadingData();
                        }

                        @Override
                        public void onError(String errorMsg, boolean Unauthenticated) {
                            if (Unauthenticated){
                                _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                            }
                            else {
                                _popUpWindowMassage.showMassage(errorMsg);
                            }
                            _loadingDataLayout.showErrorLayout();
                        }
                    });
                }
            });
        }
    }



    private void readyRecyclerViewItemTicketActive(List<TicketModel> listTickets) {
        if (_view != null){
            boolean existTicket = false;
            if (listTickets.size() > 0){
                existTicket = true;
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            RecyclerViewItemTicketClient recyclerViewItemTicketClient = new RecyclerViewItemTicketClient(_context, listTickets, new RecyclerViewItemTicketClient.OnClickItemTicket() {
                @Override
                public void onClickItem(long ticketFolderId) {
                    _intentBetweenActivity.goToInfoTicketActivity(ticketFolderId);
                }
            });
            _view.onGetListTicket(recyclerViewItemTicketClient , linearLayoutManager, existTicket);
        }
    }

    @Override
    public void gotoAddTicket() {
        if (_view != null){
            _intentBetweenActivity.goToAddTicketActivity();
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
