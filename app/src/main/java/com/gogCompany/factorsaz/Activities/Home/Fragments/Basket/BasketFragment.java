package com.gogCompany.factorsaz.Activities.Home.Fragments.Basket;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Image.IImageFactorContract;
import com.gogCompany.factorsaz.R;


public class BasketFragment extends Fragment implements IBasketContract.BasketContractView , View.OnClickListener {

    IBasketContract.BasketContractPresenter _basketContractPresenter;

    View _view;
    public BasketFragment() {

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_basket, container, false);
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
        _basketContractPresenter = new BasketPresenter(getContext() , getActivity());
    }


    private void preparationMVP() {

    }


    private void actionPage() {
    }


    @Override
    public void onClick(View v) {

    }


}