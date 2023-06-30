package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.app.Activity;
import android.content.Context;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormCategory;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormInCategory;

import java.util.List;

import Retrofit.Models.CategoryAndForm.FormCategoryModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;

public class FormFactorPresenter extends FormFactorModel implements IFormFactorContract.FormFactorPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;


    Context _context;
    Activity _activity;
    long _factorId;
    public FormFactorPresenter(Context context, Activity activity , long factorId) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;

        _intentBetweenActivity = new IntentBetweenActivity(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IFormFactorContract.FormFactorView view) {
        _view = view;

        _view.loadingGetData();
        readyData();

    }


    private void readyData() {
        if (_view != null){
            setOnReadyFormFactorData(_factorId, new OnReadyFormFactorData() {
                @Override
                public void onGetData(List<FormCategoryModel> formCategories, List<FormModel> forms, InfoFormModel infoFormSelected, FormModel formSelected, long formCategoryIdSelected) {
                    readyRecyclerViewItemFormCategory(formCategories , formCategoryIdSelected);
                    readyRecyclerItemFormsInCategory(forms);
                    _view.finishLoadingData(true , true);
                }

                @Override
                public void onError(String errorMsg , boolean unauthenticated) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.finishLoadingData(false , unauthenticated);
                }
            });
        }
    }


    private void readyRecyclerViewItemFormCategory(List<FormCategoryModel> formCategories ,  long formCategoryIdSelected){
        GridLayoutManager gridLayoutManager = new GridLayoutManager(_context, 2 , GridLayoutManager.VERTICAL , false);
        RecyclerViewItemFormCategory recyclerViewItemFormCategory = new RecyclerViewItemFormCategory(_context , formCategoryIdSelected, formCategories,
                new RecyclerViewItemFormCategory.OnClickItemFormCategory() {
                    @Override
                    public void onSelectFormCategory(long formCategoryId) {

                        onSelectItemCategory(formCategoryId);
                    }
                });
        _view.onGetListFormCategories(recyclerViewItemFormCategory , gridLayoutManager);
    }




    public void onSelectItemCategory(long categoryId) {
        if (_view != null){
            _view.startLoadingListForms();

            setOnGetListFormCategoryData(categoryId, new OnGetListFormCategoryData() {
                @Override
                public void onGetData(List<FormModel> forms, InfoFormModel infoFormSelected, FormModel formSelected, long formCategoryIdSelected) {
                    readyRecyclerItemFormsInCategory(forms);
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.finishLoadingListForms();
                }
            });
        }
    }




    private void readyRecyclerItemFormsInCategory(List<FormModel> forms) {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.HORIZONTAL , false);
            RecyclerViewItemFormInCategory recyclerViewItemFormInCategory =
                    new RecyclerViewItemFormInCategory(_context, forms,
                            new RecyclerViewItemFormInCategory.OnClickItemFormInCategoryFactor() {
                                @Override
                                public void onSelectForm(long formId) {
                                    _view.onSuccessFinishSelectedForm(formId);
                                }

                                @Override
                                public void onShowWebImageForm(String formImage) {
                                    onClickBtnZoomImageForm(formImage);
                                }
                            });
            _view.onGetListFormsInCategory(recyclerViewItemFormInCategory , linearLayoutManager);
            _view.finishLoadingListForms();
        }
    }



    public void onClickBtnZoomImageForm(String imageForm) {
        if (_view != null){
            if (imageForm!=null){
                _intentBetweenActivity.goToUrl(imageForm);
            }
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
