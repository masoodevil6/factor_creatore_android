package com.gogCompany.factorsaz.Activities.Home.Fragments.Image;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Online.OnlineFactorsPresenter;
import com.gogCompany.factorsaz.R;


public class ImageFactorFragment extends Fragment implements IImageFactorContract.ImageFactorFactorView{

    IImageFactorContract.ImageFactorPresenter _imageFactorPresenter;

    View _view;
    public ImageFactorFragment() {

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_image_factor, container, false);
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
        _imageFactorPresenter = new ImageFactorPresenter(getContext() , getActivity());
        _imageFactorPresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onDestroyView() {
        _imageFactorPresenter.onDetach();
        super.onDestroyView();
    }
}