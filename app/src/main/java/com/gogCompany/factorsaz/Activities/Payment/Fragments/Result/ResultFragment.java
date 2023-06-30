package com.gogCompany.factorsaz.Activities.Payment.Fragments.Result;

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

import com.gogCompany.factorsaz.R;


public class ResultFragment extends Fragment implements IResultContract.ResultContractView , View.OnClickListener{

    private static final String ARG_RES_NUM = "res_num";


    IResultContract.ResultContractPresenter _resultContractPresenter;

    CardView _layoutResultPayment;
    Button _btnInfoOrder;
    View _checkNet;

    View _view;
    String _resNum;
    OnGetFun _onGetFun;

    public static ResultFragment newInstance(String resNum) {
        ResultFragment fragment = new ResultFragment();
        Bundle args = new Bundle();
        args.putString(ARG_RES_NUM, resNum);
        fragment.setArguments(args);
        return fragment;
    }

    public void setOnGetFun(OnGetFun onGetFun) {
        this._onGetFun = onGetFun;
    }

    public ResultFragment() {}


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._resNum = getArguments().getString(ARG_RES_NUM);
        }
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_result, container, false);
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
        _layoutResultPayment = (CardView) _view.findViewById(R.id.cardView_resultFragment_layoutResultPayment);
        _btnInfoOrder = (Button) _view.findViewById(R.id.button_resultFragment_btnInfoOrder);
        _checkNet = (View) _view.findViewById(R.id.layout_resultFragment_layoutProgressResultPayment);
    }

    private void preparationMVP() {
        _resultContractPresenter = new ResultPresenter(_resNum , getContext() , getActivity() , getChildFragmentManager() , _checkNet);
        _resultContractPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnInfoOrder.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_resultFragment_btnInfoOrder:
                _resultContractPresenter.goToInfoOrder();
                break;
        }
    }


    @Override
    public void loadingGetData() {
        _layoutResultPayment.setVisibility(View.GONE);
    }

    @Override
    public void finishLoadingData() {
        _layoutResultPayment.setVisibility(View.VISIBLE);
    }

    @Override
    public void onGetErrorNotExistPayment() {
        _onGetFun.onGetErrorNotExistPayment();
    }

    @Override
    public void onGoToInfoOrder(String orderResNum) {
        _onGetFun.onGoToInfoOrder(orderResNum);
    }

    @Override
    public void stateShowBtnInfoOder(boolean statusPayment) {
        if (statusPayment){
            _btnInfoOrder.setVisibility(View.VISIBLE);
        }
        else {
            _btnInfoOrder.setVisibility(View.GONE);
        }
    }




    @Override
    public void onDestroyView() {
        _resultContractPresenter.onDetach();
        super.onDestroyView();
    }


    public interface OnGetFun{
        void onGetErrorNotExistPayment();
        void onGoToInfoOrder(String orderResNum);
    }



}