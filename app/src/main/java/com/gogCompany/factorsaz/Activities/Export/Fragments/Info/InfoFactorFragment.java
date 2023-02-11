package com.gogCompany.factorsaz.Activities.Export.Fragments.Info;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemProductsInfoFactor;
import com.squareup.picasso.Picasso;


public class InfoFactorFragment extends Fragment implements IInfoFactorContract.InfoFactorView, View.OnClickListener  {

    IInfoFactorContract.InfoFactorPresenter _infoFactorPresenter;

    View _view;
    Button _btnCancel , _btnNext;
    RelativeLayout _layoutInfoFactor;
    ImageView _imageLogo;
    FrameLayout _layoutProgress;
    TextView _txtResNum , _txtDateCreated ,
            _nameStore , _phoneStore , _addressStore ,
            _nameCustomer , _phoneCustomer , _addressCustomer ,
            _description, _totalPriceProduct;
    RecyclerView _listProducts;

    long _factorId;
    onClickButtons _onClickButtons;
    public InfoFactorFragment(long factorId , onClickButtons onClickButtons) {
        _onClickButtons = onClickButtons;
        _factorId = factorId;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_info_factor, container, false);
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
        _btnCancel = (Button) _view.findViewById(R.id.button_infoFactorFragment_btnCancel);
        _btnNext = (Button) _view.findViewById(R.id.button_infoFactorFragment_btnNext);

        _layoutInfoFactor = (RelativeLayout) _view.findViewById(R.id.relativeLayout_infoFactorFragment_layoutInfoFactor);
        _layoutProgress = (FrameLayout) _view.findViewById(R.id.linearLayout_infoFactorFragment_layoutProgress);


        _imageLogo = (ImageView) _view.findViewById(R.id.imageView_infoFactorFragment_imageLogo);
        _txtResNum = (TextView) _view.findViewById(R.id.textView_infoFactorFragment_txtResNum);
        _txtDateCreated = (TextView) _view.findViewById(R.id.textView_infoFactorFragment_txtDateCreated);
        _nameStore = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_nameStore);
        _phoneStore = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_phoneStore);
        _addressStore = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_addressStore);
        _nameCustomer = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_nameCustomer);
        _phoneCustomer = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_phoneCustomer);
        _addressCustomer = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_addressCustomer);
        _description = (TextView) _view.findViewById(R.id.textView_infoFactorActivity_description);
        _totalPriceProduct = (TextView) _view.findViewById(R.id.textView_footerCustomLayoutInfo_totalPriceProduct);
        _listProducts = (RecyclerView) _view.findViewById(R.id.recyclerView_infoFactorActivity_listProducts);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _infoFactorPresenter = new InfoFactorPresenter(getContext() , getActivity() , _factorId);
        _infoFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnCancel.setOnClickListener(this);
        _btnNext.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_infoFactorFragment_btnCancel:
                _onClickButtons.onClickCancel();
                break;
            case R.id.button_infoFactorFragment_btnNext:
                _onClickButtons.onClickGoNext();
                break;
        }
    }

    @Override
    public void loadingGetData() {
        _layoutInfoFactor.setVisibility(View.GONE);
        _layoutProgress.setVisibility(View.VISIBLE);
    }

    @Override
    public void finishLoadingData() {
        _layoutProgress.setVisibility(View.GONE);
        _layoutInfoFactor.setVisibility(View.VISIBLE);
    }

    @Override
    public void showImageLogo(Uri logo) {
        if (logo != null){
            Picasso.with(getContext()).load(logo).into(_imageLogo);
        }
        else {
            _imageLogo.setVisibility(View.GONE);
        }

    }

    @Override
    public void onGetErrorFactor() {
        _onClickButtons.onClickCancel();
    }

    @Override
    public void onGetDataInfoFactor(String resNum, String dateCreated, String storeName, String storePhone, String storeAddress, String customerName, String customerPhone, String customerAddress, String description, String totalPrice) {
        _txtResNum.setText(resNum);
        _txtDateCreated.setText(dateCreated);
        _nameStore.setText(storeName);
        _phoneStore.setText(storePhone);
        _addressStore.setText(storeAddress);
        _nameCustomer.setText(customerName);
        _phoneCustomer.setText(customerPhone);
        _addressCustomer.setText(customerAddress);
        _description.setText(description);
        _totalPriceProduct.setText(totalPrice);
    }

    @Override
    public void onGetListProductsFactor(RecyclerViewItemProductsInfoFactor recyclerViewItemProductsInfoFactor, LinearLayoutManager linearLayoutManager) {
        _listProducts.setLayoutManager(linearLayoutManager);
        _listProducts.setAdapter(recyclerViewItemProductsInfoFactor);
    }


    @Override
    public void onDestroyView() {
        _infoFactorPresenter.onDetach();
        super.onDestroyView();
    }



    //// ============================================================
    public interface onClickButtons{
        void onClickGoNext();
        void onClickCancel();
    }

}