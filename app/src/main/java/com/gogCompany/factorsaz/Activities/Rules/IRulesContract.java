package com.gogCompany.factorsaz.Activities.Rules;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemBasket;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemRule;

public interface IRulesContract {

    interface RulesView extends BaseView {

        void startLoadingFormInfoSubscribe();
        void finishLoadingFormInfoSubscribe();
        void hideFormInfoSubscribe();

        void onGetListRules(RecyclerViewItemRule recyclerViewItemRule , LinearLayoutManager linearLayoutManager);

    }

    interface RulesPresenter extends BasePresenter<RulesView> {
        void goToHome();
    }

}
