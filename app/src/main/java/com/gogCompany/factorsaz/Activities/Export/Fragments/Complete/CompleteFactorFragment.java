package com.gogCompany.factorsaz.Activities.Export.Fragments.Complete;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Create.CreateFactorPresenter;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Create.ICreateFactorContract;
import com.gogCompany.factorsaz.R;

public class CompleteFactorFragment extends Fragment  implements ICompleteFactorContract.CompleteFactorView ,  View.OnClickListener{

    ICompleteFactorContract.CompleteFactorPresenter _completeFactorPresenter;

    View _view;

    public CompleteFactorFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,   Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_complete_factor, container, false);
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
        _completeFactorPresenter = new CompleteFactorPresenter(getContext() , getActivity());
        _completeFactorPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onClick(View v) {

    }

    @Override
    public void onDestroyView() {
        _completeFactorPresenter.onDetach();
        super.onDestroyView();
    }

}