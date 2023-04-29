package com.gogCompany.factorsaz.FragmentComponent.InfoOrder;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.gogCompany.factorsaz.R;

import Retrofit.Models.Orders.OrderInfoPriceModel;

public class InfoCodeOffFragmentComponent extends Fragment {

    View _view;
    FrameLayout _layoutInfoCodeOff;
    TextView _textCodeOff , _textCodePrice;

    Context _context;
    private final String _codeOff;
    private final String _codeOffPriceTextPass;
    public InfoCodeOffFragmentComponent(Context context ,  String codeOff , String codeOffPriceTextPass) {
        this._context = context;
        this._codeOff = codeOff;
        this._codeOffPriceTextPass = codeOffPriceTextPass;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view =  inflater.inflate(R.layout.custom_layout_info_code_off, container, false);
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
        _layoutInfoCodeOff = (FrameLayout) _view.findViewById(R.id.linearLayout_infoCodeOffFragmentComponent_layoutInfoCodeOff);
        _textCodeOff = (TextView) _view.findViewById(R.id.textView_infoCodeOffFragmentComponent_textCodeOff);
        _textCodePrice = (TextView) _view.findViewById(R.id.textView_infoCodeOffFragmentComponent_textCodePrice);
    }

    private void readyView() {
        if (_codeOff != null && !_codeOff.equals("")){
            _layoutInfoCodeOff.setVisibility(View.VISIBLE);
            _textCodeOff.setText(_codeOff);
            _textCodePrice.setText(_codeOffPriceTextPass);
        }
        else {
            _layoutInfoCodeOff.setVisibility(View.GONE);
        }
    }


}
