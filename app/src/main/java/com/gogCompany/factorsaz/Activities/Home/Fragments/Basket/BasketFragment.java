package com.gogCompany.factorsaz.Activities.Home.Fragments.Basket;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Image.IImageFactorContract;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemBasket;


public class BasketFragment extends Fragment implements IBasketContract.BasketContractView , View.OnClickListener {

    IBasketContract.BasketContractPresenter _basketContractPresenter;

    CardView _layoutInfoBasket;
    RelativeLayout  _LayoutListBasket;
    FrameLayout _layoutNotExistBasket;
    Button _btnListSubscribes , _btnGoToListSubscribe;
    View _layoutBtnGoToPayment , _checkNet;
    RecyclerView _ListBaskets;
    TextView _textPricePayment , _textOffPricePayment , _textTotalPricePayment ;

    View _view;
    OnGetFunc _onGetFunc;
    public BasketFragment(OnGetFunc onGetFunc) {
        this._onGetFunc = onGetFunc;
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
        _layoutInfoBasket = (CardView) _view.findViewById(R.id.cardView_basketFragment_layoutInfoBasket);
        _LayoutListBasket = (RelativeLayout) _view.findViewById(R.id.relativeLayout_basketFragment_LayoutListBasket);
        _layoutNotExistBasket = (FrameLayout) _view.findViewById(R.id.frameLayout_basketFragment_layoutNotExistBasket);
        _btnListSubscribes = (Button) _view.findViewById(R.id.button_basketFragmentHome_btnListSubscribes);
        _btnGoToListSubscribe = (Button) _view.findViewById(R.id.button_fragmentBasket_btnGoToListSubscribe);
        _layoutBtnGoToPayment = (View) _view.findViewById(R.id.layout_basketFragmentHome_layoutBtnGoToPayment);
        _ListBaskets = (RecyclerView) _view.findViewById(R.id.recyclerView_basketFragmentHome_ListBaskets);
        _textPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textPricePayment);
        _textOffPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textOffPricePayment);
        _textTotalPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textTotalPricePayment);
        _checkNet = (View) _view.findViewById(R.id.layout_fragmentBasket_layoutProgressBasket);
    }


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _basketContractPresenter = new BasketPresenter(getContext() , getActivity() , _checkNet , _layoutBtnGoToPayment);
        _basketContractPresenter.onAttach(this);
    }


    private void actionPage() {
        _btnListSubscribes.setOnClickListener(this);
        _btnGoToListSubscribe.setOnClickListener(this);
    }


    @Override
    public void loadingGetData() {
        _layoutInfoBasket.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingData() {
        _layoutInfoBasket.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetListBasket(RecyclerViewItemBasket recyclerViewItemBasket, LinearLayoutManager linearLayoutManager, boolean existBasket) {
        if (existBasket){
            _LayoutListBasket.setVisibility(View.VISIBLE);
            _layoutNotExistBasket.setVisibility(View.GONE);
        }
        else {
            _LayoutListBasket.setVisibility(View.GONE);
            _layoutNotExistBasket.setVisibility(View.VISIBLE);
        }
        _ListBaskets.setLayoutManager(linearLayoutManager);
        _ListBaskets.setAdapter(recyclerViewItemBasket);
    }

    @Override
    public void onGetInfoPrice(String realPrice, String offPrice, String totalPrice) {
        _textPricePayment.setText(realPrice);
        _textOffPricePayment.setText(offPrice);
        _textTotalPricePayment.setText(totalPrice);
    }

    @Override
    public void clientNotLogin(String msg) {
        _onGetFunc.gotoLogin(msg);
    }

  /*  @Override
    public void onResume() {
        super.onResume();
        _basketContractPresenter.getListBasketClient();
    }*/


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_basketFragmentHome_btnListSubscribes:
                _basketContractPresenter.GoToListSubscribeLayout();
                break;
            case R.id.button_fragmentBasket_btnGoToListSubscribe:
                _basketContractPresenter.GoToListSubscribeLayout();
                break;
        }
    }


    @Override
    public void onDestroyView() {
        _basketContractPresenter.onDetach();
        super.onDestroyView();
    }


    public interface OnGetFunc {
        void gotoLogin(String msg);
    }



}