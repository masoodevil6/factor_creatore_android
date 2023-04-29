package com.gogCompany.factorsaz.FragmentComponent.InfoOrder;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.gogCompany.factorsaz.R;

import Retrofit.Models.Orders.OrderInfoPriceModel;

public class InfoPriceBasketFragmentComponent extends Fragment {

    TextView _textPricePayment , _textOffPricePayment , _textTotalPricePayment ;

    View _view;

    Context _context;
    OrderInfoPriceModel _orderInfoPriceModel;
    public InfoPriceBasketFragmentComponent(Context context , OrderInfoPriceModel orderInfoPriceModel) {
        this._context = context;
        this._orderInfoPriceModel = orderInfoPriceModel;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view =  inflater.inflate(R.layout.custom_layout_text_price_basket, container, false);
        return _view;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        readyView();
    }

    private void castViews() {
        _textPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textPricePayment);
        _textOffPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textOffPricePayment);
        _textTotalPricePayment = (TextView) _view.findViewById(R.id.textView_homeActivity_textTotalPricePayment);
    }

    private void readyView() {
        _textPricePayment.setText(_orderInfoPriceModel.getRealPriceText());
        _textOffPricePayment.setText(_orderInfoPriceModel.getOffPriceText());
        _textTotalPricePayment.setText(_orderInfoPriceModel.getTotalPriceText());
    }

}
