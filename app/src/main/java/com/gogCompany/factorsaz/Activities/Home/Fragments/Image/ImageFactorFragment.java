package com.gogCompany.factorsaz.Activities.Home.Fragments.Image;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Offline.OfflineFactorsFragment;
import com.gogCompany.factorsaz.Activities.Home.Fragments.Online.OnlineFactorsPresenter;
import com.gogCompany.factorsaz.R;
import com.squareup.picasso.Picasso;

import java.io.File;


public class ImageFactorFragment extends Fragment implements IImageFactorContract.ImageFactorFactorView, View.OnClickListener {

    IImageFactorContract.ImageFactorPresenter _imageFactorPresenter;

    View _view;
    ImageView _imageLogoImage  , _imageLogoNotExitImage, _imageMohrImage , _imageMohrNotExitImage;
    TextView _textImageLogoImage , _textImageMohrImage;
    Button _chooseLogoImage , _chooseMohrImage;
    View _layoutBtnSaveLogo , _layoutBtnSaveMohr;
    CardView _btnDeleteLogoImage , _btnDeleteLogoMohr;



    public static ImageFactorFragment newInstance() {
        return new ImageFactorFragment();
    }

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
        _imageLogoImage = (ImageView) _view.findViewById(R.id.imageView_imageFragmentHome_imageLogoImage);
        _imageLogoNotExitImage = (ImageView) _view.findViewById(R.id.imageView_imageFragmentHome_imageLogoNotExitImage);
        _textImageLogoImage = (TextView) _view.findViewById(R.id.textView_imageFragmentHome_textImageLogoImage);
        _chooseLogoImage = (Button) _view.findViewById(R.id.button_imageFragmentHome_chooseLogoImage);
        _layoutBtnSaveLogo = (View) _view.findViewById(R.id.layout_imageFragmentHome_layoutBtnSaveLogo);

        _imageMohrImage = (ImageView) _view.findViewById(R.id.imageView_imageFragmentHome_imageMohrImage);
        _imageMohrNotExitImage = (ImageView) _view.findViewById(R.id.imageView_imageFragmentHome_imageMohrNotExitImage);
        _textImageMohrImage = (TextView) _view.findViewById(R.id.textView_imageFragmentHome_textImageMohrImage);
        _chooseMohrImage = (Button) _view.findViewById(R.id.button_imageFragmentHome_chooseMohrImage);
        _layoutBtnSaveMohr = (View) _view.findViewById(R.id.layout_imageFragmentHome_layoutBtnSaveMohr);

        _btnDeleteLogoImage = (CardView) _view.findViewById(R.id.imageView_imageFragmentHome_btnDeleteLogoImage);
        _btnDeleteLogoMohr = (CardView) _view.findViewById(R.id.imageView_imageFragmentHome_btnDeleteLogoMohr);
    }

    private void preparationMVP() {
        _imageFactorPresenter = new ImageFactorPresenter(getContext() , getActivity() , _layoutBtnSaveLogo , _layoutBtnSaveMohr);
        _imageFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _chooseLogoImage.setOnClickListener(this);
        _chooseMohrImage.setOnClickListener(this);
        _btnDeleteLogoImage.setOnClickListener(this);
        _btnDeleteLogoMohr.setOnClickListener(this);
    }

    public void getResultSelectedImageFactor(int requestCode, int resultCode, @Nullable Intent data){
        if (_imageFactorPresenter != null){
            _imageFactorPresenter.getResultSelectedImageFactor(requestCode , resultCode , data);
        }
    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_imageFragmentHome_chooseLogoImage:
                _imageFactorPresenter.gotoChooseFileImageLogo();
                break;
            case R.id.button_imageFragmentHome_chooseMohrImage:
                _imageFactorPresenter.gotoChooseFileImageMohr();
                break;
            case R.id.imageView_imageFragmentHome_btnDeleteLogoImage:
                _imageFactorPresenter.requestDeleteImageLogoClient();
                break;
            case R.id.imageView_imageFragmentHome_btnDeleteLogoMohr:
                _imageFactorPresenter.requestDeleteMohrLogoClient();
                break;
        }
    }

    @Override
    public void showImageSelectedForLogo(Uri logoFile , String fileName) {
        Picasso.with(getContext()).load(logoFile).into(_imageLogoImage);
        _textImageLogoImage.setText(fileName);
        _imageLogoImage.setVisibility(View.VISIBLE);
        _imageLogoNotExitImage.setVisibility(View.GONE);
    }

    @Override
    public void showNotExistImageForLogo() {
        _textImageLogoImage.setText("");
        _imageLogoImage.setVisibility(View.GONE);
        _imageLogoNotExitImage.setVisibility(View.VISIBLE);
    }

    @Override
    public void showStateBtnDeleteLogoImageClient(boolean stateBtn) {
        if (stateBtn){
            _btnDeleteLogoImage.setVisibility(View.VISIBLE);
        }
        else {
            _btnDeleteLogoImage.setVisibility(View.GONE);
        }
    }

    @Override
    public void ShowOrHideBtnSaveImageLogo(boolean show) {
        if (show){
            _layoutBtnSaveLogo.setVisibility(View.VISIBLE);
        }
        else {
            _layoutBtnSaveLogo.setVisibility(View.GONE);
        }
    }


    @Override
    public void showImageSelectedForMohr(Uri mohrFile , String fileName) {
        Picasso.with(getContext()).load(mohrFile).into(_imageMohrImage);
        _textImageMohrImage.setText(fileName);
        _imageMohrImage.setVisibility(View.VISIBLE);
        _imageMohrNotExitImage.setVisibility(View.GONE);
    }

    @Override
    public void showNotExistImageForMohr() {
        _textImageMohrImage.setText("");
        _imageMohrImage.setVisibility(View.GONE);
        _imageMohrNotExitImage.setVisibility(View.VISIBLE);
    }

    @Override
    public void showStateBtnDeleteMohrImageClient(boolean stateBtn) {
        if (stateBtn){
            _btnDeleteLogoMohr.setVisibility(View.VISIBLE);
        }
        else {
            _btnDeleteLogoMohr.setVisibility(View.GONE);
        }
    }

    @Override
    public void ShowOrHideBtnSaveImageMohr(boolean show) {
        if (show){
            _layoutBtnSaveMohr.setVisibility(View.VISIBLE);
        }
        else {
            _layoutBtnSaveMohr.setVisibility(View.GONE);
        }
    }


    public void onRequestPermissionsResultInFragment(int requestCode, String[] permissions, int[] grantResults) {
        _imageFactorPresenter.onRequestPermissionsResult(requestCode , permissions , grantResults);
    }

    @Override
    public void onDestroyView() {
        _imageFactorPresenter.onDetach();
        super.onDestroyView();
    }


}