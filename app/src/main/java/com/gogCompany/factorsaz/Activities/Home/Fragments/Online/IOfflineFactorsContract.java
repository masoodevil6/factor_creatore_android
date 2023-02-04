package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Offline.IOnlineFactorsContract;
import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IOfflineFactorsContract {

    interface OfflineFactorView extends BaseView {

    }

    interface OfflineFactorPresenter extends BasePresenter<IOfflineFactorsContract.OfflineFactorView> {

    }
}
