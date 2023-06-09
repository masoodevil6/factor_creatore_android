package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemFormInCategory;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemPageForm;
import com.squareup.picasso.Picasso;


public class FormFactorFragment extends Fragment implements IFormFactorContract.FormFactorView , View.OnClickListener{

    IFormFactorContract.FormFactorPresenter _formFactorPresenter;
    View _view;

    RelativeLayout _layoutFormFactor;
    FrameLayout _layoutProgress ,
            _layoutListForms , _layoutProgressListForms ,
            _layoutNotSelectedForm , _layoutProgressInfoForm;
    LinearLayout _layoutInfoForm;
    Button _btnBack , _btnNext;
    Spinner _spinnerSelectCategory;
    ImageView _imageForm;
    View _btnZoomImage;
    RecyclerView _listForms;

    onClickButtons _onClickButtons;
    long _factorId;
    public FormFactorFragment(long factorId , onClickButtons onClickButtons) {
        _factorId = factorId;
        _onClickButtons = onClickButtons;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,   Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_form_factor, container, false);
        return _view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _btnBack = (Button) _view.findViewById(R.id.button_formFactorFragment_btnBack);
        _btnNext = (Button) _view.findViewById(R.id.button_formFactorFragment_btnNext);

        _layoutFormFactor = (RelativeLayout) _view.findViewById(R.id.relativeLayout_formFactorFragment_layoutFormFactor);
        _layoutProgress = (FrameLayout) _view.findViewById(R.id.linearLayout_formFactorFragment_layoutProgress);
        _spinnerSelectCategory = (Spinner) _view.findViewById(R.id.spinner_infoFactorActivity_spinnerSelectCategory);

        _layoutListForms = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutListForms);
        _layoutProgressListForms = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutProgressListForms);
        _listForms = (RecyclerView) _view.findViewById(R.id.recyclerView_infoFactorActivity_listForms);

        _layoutInfoForm = (LinearLayout) _view.findViewById(R.id.linearLayout_infoFactorActivity_layoutInfoForm);
        _layoutProgressInfoForm = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutProgressInfoForm);
        _layoutNotSelectedForm = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutNotSelectedForm);
        _imageForm = (ImageView) _view.findViewById(R.id.imageView_infoFactorActivity_imageForm);
        _btnZoomImage = (View) _view.findViewById(R.id.layout_infoFactorActivity_btnZoomImage);
    }

    private void preparationMVP() {
        _formFactorPresenter = new FormFactorPresenter(getContext() , getActivity() , _factorId);
        _formFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnBack.setOnClickListener(this);
        _btnNext.setOnClickListener(this);
        _btnZoomImage.setOnClickListener(this);

        _spinnerSelectCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                _formFactorPresenter.onSelectItemCategory(parent.getItemAtPosition(position).toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_formFactorFragment_btnBack:
                _onClickButtons.onClickGoBack(true);
                break;
            case R.id.button_formFactorFragment_btnNext:
                _formFactorPresenter.onCheckFinishSelectForm();
                break;
            case R.id.layout_infoFactorActivity_btnZoomImage:
                _formFactorPresenter.onClickBtnZoomImageForm();
                break;
        }
    }



    @Override
    public void loadingGetData() {
        _layoutFormFactor.setVisibility(View.GONE);
        _layoutProgress.setVisibility(View.VISIBLE);
    }

    @Override
    public void finishLoadingData(boolean success, boolean unauthenticated) {
        _layoutProgress.setVisibility(View.GONE);
        _layoutFormFactor.setVisibility(View.VISIBLE);
        if (!success){
            _onClickButtons.onClickGoBack(unauthenticated);
        }
    }

    @Override
    public void onGetArrayAdapterFormCategories(ArrayAdapter<String> arrayAdapter , int keyCategoryDefaultSelected) {
        _spinnerSelectCategory.setAdapter(arrayAdapter);
        _spinnerSelectCategory.setSelection( keyCategoryDefaultSelected);
    }






    @Override
    public void startLoadingListForms() {
        _layoutListForms.setVisibility(View.GONE);
        _layoutProgressListForms.setVisibility(View.VISIBLE);
    }

    @Override
    public void finishLoadingListForms() {
        _layoutListForms.setVisibility(View.VISIBLE);
        _layoutProgressListForms.setVisibility(View.GONE);
    }

    @Override
    public void onGetListFormsInCategory(RecyclerViewItemFormInCategory recyclerViewItemFormInCategory, LinearLayoutManager linearLayoutManager) {
        _listForms.setLayoutManager(linearLayoutManager);
        _listForms.setAdapter(recyclerViewItemFormInCategory);
    }






    @Override
    public void startLoadingInfoForm() {
        _layoutInfoForm.setVisibility(View.GONE);
        _layoutNotSelectedForm.setVisibility(View.GONE);
        _layoutProgressInfoForm.setVisibility(View.VISIBLE);
    }

    @Override
    public void finishLoadingInfoForm() {
        _layoutInfoForm.setVisibility(View.VISIBLE);
        _layoutNotSelectedForm.setVisibility(View.GONE);
        _layoutProgressInfoForm.setVisibility(View.GONE);
    }

    @Override
    public void errorNotSelectedForm() {
        _layoutInfoForm.setVisibility(View.GONE);
        _layoutNotSelectedForm.setVisibility(View.VISIBLE);
        _layoutProgressInfoForm.setVisibility(View.GONE);
    }

    @Override
    public void onGetDataFormSelected(String formUrlImage) {
        Picasso.with(getContext()).load(formUrlImage).into(_imageForm);
    }



    @Override
    public void onSuccessFinishSelectedForm(long formId) {
        _onClickButtons.onClickGoNext(formId);
    }




    @Override
    public void onDestroyView() {
        _formFactorPresenter.onDetach();
        super.onDestroyView();
    }


    //// ============================================================
    public interface onClickButtons{
        void onClickGoNext(long formId);
        void onClickGoBack(boolean unauthenticated);
    }

}