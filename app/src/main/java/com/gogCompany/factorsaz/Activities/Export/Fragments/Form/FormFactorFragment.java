package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormCategory;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormInCategory;


public class FormFactorFragment extends Fragment implements IFormFactorContract.FormFactorView , View.OnClickListener{

    private static final String ARG_FACTOR_ID = "factor_id";

    IFormFactorContract.FormFactorPresenter _formFactorPresenter;
    View _view;

    RelativeLayout _layoutFormFactor;
    FrameLayout _layoutProgress ,
            _layoutListForms , _layoutProgressListForms;
    Button _btnBack;

    RecyclerView _listForms , _listFormCategories;

    onClickButtons _onClickButtons;
    long _factorId;

    public static FormFactorFragment newInstance(long factorId) {
        FormFactorFragment fragment = new FormFactorFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_FACTOR_ID, factorId);
        fragment.setArguments(args);
        return fragment;
    }

    public void setOnClickButtons(onClickButtons onClickButtons) {
        _onClickButtons = onClickButtons;
    }


    public FormFactorFragment() {}



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._factorId = getArguments().getLong(ARG_FACTOR_ID);
        }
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

        _layoutFormFactor = (RelativeLayout) _view.findViewById(R.id.relativeLayout_formFactorFragment_layoutFormFactor);
        _layoutProgress = (FrameLayout) _view.findViewById(R.id.linearLayout_formFactorFragment_layoutProgress);

        _layoutListForms = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutListForms);
        _layoutProgressListForms = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutProgressListForms);
        _listForms = (RecyclerView) _view.findViewById(R.id.recyclerView_infoFactorActivity_listForms);

        _listFormCategories = (RecyclerView) _view.findViewById(R.id.recyclerView_infoFactorActivity_listFormCategories);
    }

    private void preparationMVP() {
        _formFactorPresenter = new FormFactorPresenter(getContext() , getActivity() , _factorId);
        _formFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnBack.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_formFactorFragment_btnBack:
                _onClickButtons.onClickGoBack();
                break;
        }
    }



    @Override
    public void loadingGetData() {
        _layoutFormFactor.setVisibility(View.GONE);
        _layoutProgress.setVisibility(View.VISIBLE);
    }




    @Override
    public void setBackFinishLoadingData() {

    }

    @Override
    public void successFinishLoadingData() {
        FinishLoadingData();
    }

    @Override
    public void unauthenticatedFinishLoadingData() {
        FinishLoadingData();
        _onClickButtons.onClickGoBack();
    }

    public void FinishLoadingData(){
        _layoutProgress.setVisibility(View.GONE);
        _layoutFormFactor.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetErrorFactor(String msgError) {
        _onClickButtons.onGetErrorMsg(msgError);
    }


    @Override
    public void onGetListFormCategories(RecyclerViewItemFormCategory recyclerViewItemFormCategory, GridLayoutManager gridLayoutManager) {
        _listFormCategories.setLayoutManager(gridLayoutManager);
        _listFormCategories.setAdapter(recyclerViewItemFormCategory);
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
    public void onSuccessFinishSelectedForm(long formId) {
        if (_onClickButtons != null){
            _onClickButtons.onClickGoNext(formId);
        }
    }




    @Override
    public void onDestroyView() {
        _formFactorPresenter.onDetach();
        super.onDestroyView();
    }


    //// ============================================================
    public interface onClickButtons{
        void onClickGoNext(long formId);
        void onClickGoBack();
        void unauthenticatedFinishLoadingData();
        void onGetErrorMsg(String msgError);
    }

}