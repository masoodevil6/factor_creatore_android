package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IOnlineFactorsContract {

    interface OnlineFactorView extends BaseView {

    }

    interface OnlineFactorPresenter extends BasePresenter<IOnlineFactorsContract.OnlineFactorView> {

    }

}
