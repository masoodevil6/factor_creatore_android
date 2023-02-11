package com.gogCompany.factorsaz.Activities.Export.Fragments.Form;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Info.InfoFactorPresenter;
import com.gogCompany.factorsaz.R;


public class FormFactorFragment extends Fragment implements IFormFactorContract.FormFactorView , View.OnClickListener{

    IFormFactorContract.FormFactorPresenter _formFactorPresenter;
    View _view;


    public FormFactorFragment() {
        // Required empty public constructor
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

    }

    private void preparationMVP() {
        _formFactorPresenter = new FormFactorPresenter(getContext() , getActivity());
        _formFactorPresenter.onAttach(this);
    }

    private void actionPage() {

    }


    @Override
    public void onClick(View v) {

    }


    @Override
    public void onDestroyView() {
        _formFactorPresenter.onDetach();
        super.onDestroyView();
    }


}