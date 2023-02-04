package com.gogCompany.factorsaz.Activities.Home.Fragments.Offline;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.Activities.Login.Fragments.Register.RegisterLoginPresenter;
import com.gogCompany.factorsaz.R;


public class OnlineFactorsFragment extends Fragment implements IOnlineFactorsContract.OnlineFactorView {

    IOnlineFactorsContract.OnlineFactorPresenter _onlineFactorPresenter;

    View _view;
    public OnlineFactorsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_online_factors, container, false);
        return _view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _onlineFactorPresenter = new OnlineFactorsPresenter(getContext());
        _onlineFactorPresenter.onAttach(this);
    }


    @Override
    public void onDestroyView() {
        _onlineFactorPresenter.onDetach();
        super.onDestroyView();
    }


}