package com.gogCompany.factorsaz.Activities.Subscribe.List;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IListSubscribeContract {

    interface ListSubscribeView extends BaseView {
    }

    interface ListSubscribePresenter extends BasePresenter<IListSubscribeContract.ListSubscribeView> {
        void goToHome();
    }
}
