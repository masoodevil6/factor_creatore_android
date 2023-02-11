package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IFormFactorContract {

    interface FormFactorView extends BaseView {

    }

    interface FormFactorPresenter extends BasePresenter<IFormFactorContract.FormFactorView> {

    }
}
