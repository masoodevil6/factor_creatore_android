package com.gogCompany.factorsaz.Activities.Export.Fragments.Create;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface ICreateFactorContract {

    interface CreateFactorView extends BaseView {
        void onGetValueProgress(int percent , String percentText , String msg);
        void onFinishGetErrorProgress(String msgError);
        void onFinishGetSuccessProgress(String resNum);
    }

    interface CreateFactorPresenter extends BasePresenter<ICreateFactorContract.CreateFactorView> {

    }

}
