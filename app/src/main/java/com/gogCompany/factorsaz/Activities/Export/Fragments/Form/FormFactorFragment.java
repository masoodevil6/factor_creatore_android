package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Info.InfoFactorPresenter;
import com.gogCompany.factorsaz.R;


public class FormFactorFragment extends Fragment implements IFormFactorContract.FormFactorView , View.OnClickListener{

    IFormFactorContract.FormFactorPresenter _formFactorPresenter;
    View _view;

    RelativeLayout _layoutFormFactor;
    FrameLayout _layoutProgress ,
            _layoutListForms , _layoutProgressListForms ,
            _layoutProgressInfoForm;
    LinearLayout _layoutInfoForm;
    Button _btnBack , _btnNext;
    Spinner _spinnerSelectStore , _spinnerSelectSizeForm;
    ImageView _imageForm;
    TextView _txtStatusForm , _txtTitleForm;
    RecyclerView _listForms , _listPagesForm;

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


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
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

        _spinnerSelectStore = (Spinner) _view.findViewById(R.id.spinner_infoFactorActivity_spinnerSelectStore);

        _layoutListForms = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutListForms);
        _layoutProgressListForms = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutProgressListForms);
        _listForms = (RecyclerView) _view.findViewById(R.id.recyclerView_infoFactorActivity_listForms);

        _layoutInfoForm = (LinearLayout) _view.findViewById(R.id.linearLayout_infoFactorActivity_layoutInfoForm);
        _layoutProgressInfoForm = (FrameLayout) _view.findViewById(R.id.frameLayout_formFactorFragment_layoutProgressInfoForm);
        _imageForm = (ImageView) _view.findViewById(R.id.imageView_infoFactorActivity_imageForm);
        _txtStatusForm = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_txtStatusForm);
        _txtTitleForm = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_txtTitleForm);
        _listPagesForm = (RecyclerView) _view.findViewById(R.id.recyclerView__infoFactorActivity_listPagesForm);
        _spinnerSelectSizeForm = (Spinner) _view.findViewById(R.id.spinner_infoFactorActivity_spinnerSelectSizeForm);
    }

    private void preparationMVP() {
        _formFactorPresenter = new FormFactorPresenter(getContext() , getActivity());
        _formFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnBack.setOnClickListener(this);
        _btnNext.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_formFactorFragment_btnBack:
                _onClickButtons.onClickGoBack();
                break;
            case R.id.button_formFactorFragment_btnNext:
                //_onClickButtons.onClickGoNext();
                break;
        }
    }



    @Override
    public void loadingGetData() {
        _layoutFormFactor.setVisibility(View.GONE);
        _layoutProgress.setVisibility(View.VISIBLE);
    }

    @Override
    public void finishLoadingData() {
        _layoutProgress.setVisibility(View.GONE);
        _layoutFormFactor.setVisibility(View.VISIBLE);
    }



    public void startLoadingListForms() {
        _layoutListForms.setVisibility(View.GONE);
        _layoutProgressListForms.setVisibility(View.VISIBLE);
    }

    public void finishLoadingListForms() {
        _layoutListForms.setVisibility(View.GONE);
        _layoutProgressListForms.setVisibility(View.VISIBLE);
    }




    public void startLoadingInfoForm() {
        _layoutInfoForm.setVisibility(View.GONE);
        _layoutProgressInfoForm.setVisibility(View.VISIBLE);
    }

    public void finishLoadingInfoForm() {
        _layoutInfoForm.setVisibility(View.GONE);
        _layoutProgressInfoForm.setVisibility(View.VISIBLE);
    }




    @Override
    public void onDestroyView() {
        _formFactorPresenter.onDetach();
        super.onDestroyView();
    }


    //// ============================================================
    public interface onClickButtons{
        void onClickGoNext();
        void onClickGoBack();
    }

}