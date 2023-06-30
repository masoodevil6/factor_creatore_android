package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading.RecyclerViewItemMessageClient;

import java.util.List;

import Retrofit.Models.Messages.MessageModel;

public class MessagesPanelPresenter extends MessagesPanelModel implements IMessagesPanelContract.MessagesPanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    CrazyLoading<MessageModel,RecyclerViewItemMessageClient> crazyLoading;
    IntentBetweenActivity _intentBetweenActivity;

    Context _context;
    Activity _activity;
    View _checkNet;
    RecyclerView _recyclerView;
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

            crazyLoading = new CrazyLoading<MessageModel , RecyclerViewItemMessageClient>(_context, _checkNet, _recyclerView, linearLayoutManager,
                    new CrazyLoading.OnGetStatusLoading<MessageModel , RecyclerViewItemMessageClient>() {
                @Override
                public void onGetDataResponse(int page, IPublicCallBackResponse<MessageModel> publicCallBackResponse) {
                    setOnGetListMessagesClient(page , publicCallBackResponse);
                }

                @Override
                public RecyclerViewItemMessageClient onReadyRecyclerViewItem(List<MessageModel> data) {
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

    private RecyclerViewItemMessageClient readyRecyclerViewItemMessageClient(List<MessageModel> listMessages) {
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
