package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.text.Spanned;
import android.widget.ArrayAdapter;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFormInCategory;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemOnlineFactor;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPageForm;

public interface IFormFactorContract {

    interface FormFactorView extends BaseView {
        void loadingGetData();
        void finishLoadingData(boolean success , boolean unauthenticated);
        void onGetArrayAdapterFormCategories( ArrayAdapter<String> arrayAdapter , int keyCategoryDefaultSelected);


        void startLoadingListForms();
        void finishLoadingListForms();
        void onGetListFormsInCategory(RecyclerViewItemFormInCategory recyclerViewItemFormInCategory , LinearLayoutManager linearLayoutManager);

        void startLoadingInfoForm();
        void finishLoadingInfoForm();
        void errorNotSelectedForm();
        void onGetDataFormSelected(String formName , String formStatus , String formUrlImage , String formDescription);
        void onGetListPagesInForm(RecyclerViewItemPageForm recyclerViewItemPageForm , LinearLayoutManager linearLayoutManager);
        void onGetArrayAdapterPagesInForm( ArrayAdapter<String> arrayAdapter);

        void onSuccessFinishSelectedForm(long formId , String pageTitle);
        void onFailedFinishSelectedForm(String slug);

    }

    interface FormFactorPresenter extends BasePresenter<IFormFactorContract.FormFactorView> {

        void onSelectItemCategory(String titleForm);

        void onCheckFinishSelectForm(String pageTitle);

        void onClickBtnZoomImageForm();

    }
}
