package com.gogCompany.factorsaz.Activities.Home.Fragments.Image;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentActivity;

public class ImageFactorPresenter extends ImageFactorModel  implements IImageFactorContract.ImageFactorPresenter{

    IImageFactorContract.ImageFactorFactorView _view;

    Context _context;
    Activity _activity;
    public ImageFactorPresenter(Context context, FragmentActivity activity) {
        super(context);
        _context = context;
        _activity = activity;
    }

    @Override
    public void onAttach(IImageFactorContract.ImageFactorFactorView view) {
        _view = view;
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
