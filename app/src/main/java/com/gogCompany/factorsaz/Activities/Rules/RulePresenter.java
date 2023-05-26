package com.gogCompany.factorsaz.Activities.Rules;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Basket.BasketModel;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemRule;

import java.util.List;

import Retrofit.Models.Orders.ResultListBasketModel;
import Retrofit.Models.Rules.RuleModel;

public class RulePresenter extends RulesModel implements IRulesContract.RulesPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    LoadingDataLayout loadingDataLayout;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public RulePresenter(Context context , Activity activity , View _checkNet) {
        super(context);
        this._context = context;
        this._activity = activity;

        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        loadingDataLayout=new LoadingDataLayout(context , _checkNet);
    }

    @Override
    public void onAttach(IRulesContract.RulesView view) {
        this._view = view;

        getListRules();
    }

    private void getListRules() {
        if (_view != null){
            _view.startLoadingFormInfoSubscribe();

            loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
                @Override
                public void onFinish() {
                    setOnGetMoreSubscribeLoading(new OnGetListRules() {
                        @Override
                        public void onGetListRules(List<RuleModel> listRules) {
                            readyRecyclerViewItemRules(listRules);
                            loadingDataLayout.finishLoadingData();
                            _view.finishLoadingFormInfoSubscribe();
                        }

                        @Override
                        public void onGetError(String msgError) {
                            _popUpWindowMassage.showMassage(msgError);
                            _view.hideFormInfoSubscribe();
                            loadingDataLayout.showErrorLayout();
                        }
                    });
                }
            });
        }
    }

    private void readyRecyclerViewItemRules(List<RuleModel> listRules) {
        if (_view != null){
            RecyclerViewItemRule recyclerViewItemRule = new RecyclerViewItemRule(_context , listRules);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            _view.onGetListRules(recyclerViewItemRule , linearLayoutManager);
        }
    }


    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            this._view = null;
        }
    }
}
