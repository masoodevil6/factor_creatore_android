package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Subscribe;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribeActive;

import java.util.List;

import Retrofit.Models.Subscribes.SubscribesModel;

public class SubscribePanelPresenter extends SubscribePanelModel implements ISubscribePanelContract.SubscribePanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    LoadingDataLayout _loadingDataLayout;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public SubscribePanelPresenter(Context context, Activity activity , View _checkNet) {
        super(context);
        _context = context;
        _activity = activity;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _loadingDataLayout=new LoadingDataLayout(context , _checkNet);
    }

    @Override
    public void onAttach(ISubscribePanelContract.SubscribePanelView view) {
        _view = view;

        _loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getListSubscribesActive();
            }
        });
    }

    private void getListSubscribesActive() {
        if (_view != null){
            setOnGetSubscribesActiveClient(new OnGetSubscribesActiveClient() {
                @Override
                public void onGetListSubscribes(List<SubscribesModel> listSubscribes) {
                    readyRecyclerViewItemSubscribeActive(listSubscribes);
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
    }

    private void readyRecyclerViewItemSubscribeActive(List<SubscribesModel> listSubscribes) {
        if (_view != null){
            boolean existSubscribe = false;
            if (listSubscribes.size() > 0){
                existSubscribe = true;
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemSubscribeActive recyclerViewItemSubscribeActive = new RecyclerViewItemSubscribeActive(_context , listSubscribes);

            _view.onGetListSubscribeActive(recyclerViewItemSubscribeActive , linearLayoutManager , existSubscribe);
        }
    }


    @Override
    public void gotoListSubscribesActivity() {
        if (_view != null){
            _intentBetweenActivity.goToListSubscribesActivity();
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
