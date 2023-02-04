package com.gogCompany.factorsaz.Activities.Home.Fragments.Online;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Offline.OnlineFactorsPresenter;
import com.gogCompany.factorsaz.R;


public class OfflineFactorsFragment extends Fragment implements IOfflineFactorsContract.OfflineFactorView {

    IOfflineFactorsContract.OfflineFactorPresenter _offlineFactorPresenter;
    View _View;

    public OfflineFactorsFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        _View = inflater.inflate(R.layout.fragment_offline_factors, container, false);
        return _View;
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
        _offlineFactorPresenter = new OfflineFactorPresenter(getContext());
        _offlineFactorPresenter.onAttach(this);
    }


    @Override
    public void onDestroyView() {
        _offlineFactorPresenter.onDetach();
        super.onDestroyView();
    }

}