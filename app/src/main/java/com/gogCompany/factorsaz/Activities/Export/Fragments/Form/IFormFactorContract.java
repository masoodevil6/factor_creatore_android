package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IFormFactorContract {

    interface FormFactorView extends BaseView {
        void loadingGetData();
        void finishLoadingData();


    }

    interface FormFactorPresenter extends BasePresenter<IFormFactorContract.FormFactorView> {

    }
}
