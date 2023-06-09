package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.widget.ArrayAdapter;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFormInCategory;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPageForm;

import java.util.ArrayList;
import java.util.List;

import Retrofit.Models.CategoryAndForm.FormCategoryModel;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormModel;
import Retrofit.Models.CategoryAndForm.InfoForm.InfoFormPageModel;

public class FormFactorPresenter extends FormFactorModel implements IFormFactorContract.FormFactorPresenter {

    PopUpWindowMassage _popUpWindowMassage;

    List<FormCategoryModel> _formCategories = new ArrayList<>();
    List<FormModel> _forms = new ArrayList<>();
    InfoFormModel _infoFormSelected = new InfoFormModel();
    FormModel _formSelected = new FormModel();
    IntentBetweenActivity _intentBetweenActivity;
    long _formCategoryIdSelected = 0;

    String imageFormSrc=null;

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
                    _formCategories = formCategories;
                    _forms = forms;
                    _infoFormSelected = infoFormSelected;
                    _formSelected = formSelected;
                    _formCategoryIdSelected = formCategoryIdSelected;

                    readyArrayAdapterFormCategories();
                    readyRecyclerItemFormsInCategory();
                    readyInfoFormFactorSelected();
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

    private void readyArrayAdapterFormCategories(){
        if (_view != null){
            int keyCategoryDefaultSelected = 0;
            if (_formCategoryIdSelected > 0){
                for (int i=0 ; i<_formCategories.size() ; i++){
                    if (_formCategories.get(i).getId() == _formCategoryIdSelected){
                        keyCategoryDefaultSelected = i;
                        break;
                    }
                }
            }

            List<String> listTitleCategory = new ArrayList<>();
            for (FormCategoryModel itemFormCategory: _formCategories) {
                listTitleCategory.add(itemFormCategory.getTitle());
            }

            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(_context , android.R.layout.simple_spinner_item , listTitleCategory);
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            _view.onGetArrayAdapterFormCategories(arrayAdapter , keyCategoryDefaultSelected);
        }
    }







    @Override
    public void onSelectItemCategory(String titleForm) {
        if (_view != null){
            long categoryId = 0;
            for (FormCategoryModel itemFormCategory: _formCategories) {
                if (itemFormCategory.getTitle().equals(titleForm)){
                    categoryId = itemFormCategory.getId();
                    break;
                }
            }

            _view.startLoadingListForms();
            _view.startLoadingInfoForm();

            setOnGetListFormCategoryData(categoryId, new OnGetListFormCategoryData() {
                @Override
                public void onGetData(List<FormModel> forms, InfoFormModel infoFormSelected, FormModel formSelected, long formCategoryIdSelected) {
                    _forms = forms;
                    _infoFormSelected = infoFormSelected;
                    _formSelected = formSelected;
                    _formCategoryIdSelected = formCategoryIdSelected;

                    readyRecyclerItemFormsInCategory();
                    readyInfoFormFactorSelected();
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.finishLoadingListForms();
                    _view.finishLoadingInfoForm();
                }
            });
        }
    }




    private void readyRecyclerItemFormsInCategory() {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            RecyclerViewItemFormInCategory recyclerViewItemFormInCategory =
                    new RecyclerViewItemFormInCategory(_context, _forms,
                            new RecyclerViewItemFormInCategory.OnClickItemFormInCategoryFactor() {
                                @Override
                                public void onSelectForm(long formId) {
                                    getDataItemFormSelected(formId);
                                }
                            });
            _view.onGetListFormsInCategory(recyclerViewItemFormInCategory , linearLayoutManager);
            _view.finishLoadingListForms();
        }
    }


    private void getDataItemFormSelected(long formId) {
        if (_view != null){
            _view.startLoadingInfoForm();
            setOnGetFormCategoryData(formId, new OnGetFormCategoryData() {
                @Override
                public void onGetData(InfoFormModel infoFormSelected, FormModel formSelected) {
                    _infoFormSelected = infoFormSelected;
                    _formSelected = formSelected;

                    readyInfoFormFactorSelected();
                }

                @Override
                public void onError(String errorMsg) {
                    _popUpWindowMassage.showMassage(errorMsg);
                    _view.errorNotSelectedForm();
                }
            });
        }
    }


    private void readyInfoFormFactorSelected() {
        if (_view != null){
            if (_formSelected != null && _formSelected.getId() > 0){
                if (_formSelected.getImages() != null){
                    imageFormSrc =  _formSelected.getImages().getCurrentImageSource();
                }

                _view.onGetDataFormSelected(imageFormSrc);
                _view.finishLoadingInfoForm();
            }
            else {
                _view.errorNotSelectedForm();
            }
        }
    }





    @Override
    public void onCheckFinishSelectForm() {
        if (_view != null && _formSelected!= null){
            _view.onSuccessFinishSelectedForm(_formSelected.getId());
        }
        else {
            _popUpWindowMassage.showMassage(_context.getString(R.string.Errors_getErrorNotSelectedForm));
        }

    }

    @Override
    public void onClickBtnZoomImageForm() {
        if (_view != null){
            if (imageFormSrc!=null){
                _intentBetweenActivity.goToUrl(imageFormSrc);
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
