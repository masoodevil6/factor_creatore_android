package com.gogCompany.factorsaz.Activities.Export.Fragments.Page;

import android.widget.ArrayAdapter;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemPageForm;

public interface IPageFormContract {

    interface IPageFormView extends BaseView {

        void startLoadingInfoForm();
        void finishLoadingInfoForm();
        void onGetErrorFactor(String msgError);
        void onSuccessFinish(long formId , String pageTitle);
        void onFailedFinishSelectedForm(String slug);
        void existErrorForForm(boolean unauthenticated);



        void onGetDataFormSelected(String formName , String formStatus , String formUrlImage , String formDescription);
        void onGetListPagesInForm(RecyclerViewItemPageForm recyclerViewItemPageForm , LinearLayoutManager linearLayoutManager);
        void onGetArrayAdapterPagesInForm( ArrayAdapter<String> arrayAdapter);

    }

    interface IPageFormPresenter extends BasePresenter<IPageFormContract.IPageFormView> {

        void onCheckFinishSelectForm(String pageTitle);

        void onClickBtnZoomImageForm();
    }

}
