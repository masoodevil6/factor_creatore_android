package com.gogCompany.factorsaz.Activities.Export.Fragments.Page;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.R;


public class PageFormFragment extends Fragment implements IPageFormContract.IPageFormView  {

    IPageFormContract.IPageFormPresenter _pageFormPresenter;

    View _view;

    long factorId;
    long formId;
    public PageFormFragment(long factorId , long formId) {
        this.factorId = factorId;
        this.formId = formId;
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_page_form, container, false);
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
        _pageFormPresenter = new PageFormPresenter(getContext() , getActivity());
        _pageFormPresenter.onAttach(this);
    }

    private void actionPage() {

    }



    @Override
    public void onDestroyView() {
        _pageFormPresenter.onDetach();
        super.onDestroyView();
    }

}