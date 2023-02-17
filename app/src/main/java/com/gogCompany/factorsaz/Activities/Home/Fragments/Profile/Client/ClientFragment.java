package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.R;

public class ClientFragment extends Fragment implements ClientContract.ClientView {

    ClientContract.ClientPresenter _clientPresenter;

    View _view;

    public ClientFragment() {

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view =  inflater.inflate(R.layout.fragment_client, container, false);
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

    }

    private void preparationMVP() {
        _clientPresenter = new ClientPresenter(getContext() , getActivity() );
    }

    private void actionPage() {

    }

    @Override
    public void onDestroyView() {
        _clientPresenter.onDetach();
        super.onDestroyView();
    }
}