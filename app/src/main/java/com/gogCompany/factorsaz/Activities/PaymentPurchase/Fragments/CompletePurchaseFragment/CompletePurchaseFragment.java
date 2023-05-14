package com.gogCompany.factorsaz.Activities.PaymentPurchase.Fragments.CompletePurchaseFragment;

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

import ir.cafebazaar.poolakey.entity.PurchaseInfo;


public class CompletePurchaseFragment extends Fragment implements ICompletePurchasePresenter.CompletePurchaseContractView {

    ICompletePurchasePresenter.CompletePurchaseContractPresenter _completePurchaseContractPresenter;

    View _view;

    PurchaseInfo _purchaseInfo;
    public CompletePurchaseFragment(PurchaseInfo purchaseInfo) {
        this._purchaseInfo = purchaseInfo;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_complete_purchase, container, false);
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
        _completePurchaseContractPresenter = new CompletePurchasePresenter(_purchaseInfo , getContext(), getActivity());
        _completePurchaseContractPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onDestroyView() {
        _completePurchaseContractPresenter.onDetach();
        super.onDestroyView();
    }
}