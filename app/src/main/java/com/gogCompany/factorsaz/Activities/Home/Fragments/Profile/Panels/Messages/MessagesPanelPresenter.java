package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Tickets.TicketPanelModel;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemCommentClient;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemMessageClient;

import java.util.List;

import Retrofit.Models.ListResultRequestModel;
import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Tickets.TicketModel;

public class MessagesPanelPresenter extends MessagesPanelModel implements IMessagesPanelContract.MessagesPanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    CrazyLoading<RecyclerViewItemMessageClient> crazyLoading;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    Activity _activity;
    View _checkNet;
    RecyclerView _recyclerView;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public MessagesPanelPresenter(Context context , Activity activity , View checkNet , RecyclerView recyclerView) {
        super(context);
        this._context = context;
        this._activity = activity;
        this._checkNet = checkNet;
        this._recyclerView = recyclerView;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IMessagesPanelContract.MessagesPanelView view) {
        this._view = view;

        onGetListMessages();
    }

    private void onGetListMessages() {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            crazyLoading = new CrazyLoading<>(_context, _checkNet, _recyclerView, linearLayoutManager, new CrazyLoading.OnGetStatusLoading<RecyclerViewItemMessageClient>() {
                @Override
                public void onGetDataResponse(int page, IPublicCallBackResponse publicCallBackResponse) {
                    setOnGetListMessagesClient(page , publicCallBackResponse);
                }

                @Override
                public RecyclerViewItemMessageClient onReadyRecyclerViewItem(List data) {
                    return readyRecyclerViewItemMessageClient(data);
                }

                @Override
                public void onGetError(String msgError) {
                    _popUpWindowMassage.showMassage(msgError);
                }

                @Override
                public void onGetStatusExistRecordForFirst(boolean statusExist) {

                }

                @Override
                public void onErrorUnauthenticated(String errorMsg) {
                    _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                }
            });
        }
    }

    private RecyclerViewItemMessageClient readyRecyclerViewItemMessageClient(List listMessages) {
        if (_view != null){
            if (listMessages.size() == 0){
                _view.showNotExistComment();
            }
            else {
                _view.showListComments();
            }

            return new RecyclerViewItemMessageClient(_context , listMessages);
        }
        return null;
    }


    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }
}
