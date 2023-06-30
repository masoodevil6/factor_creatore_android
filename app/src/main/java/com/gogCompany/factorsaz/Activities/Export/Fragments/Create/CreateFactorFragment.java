package com.gogCompany.factorsaz.Activities.Export.Fragments.Create;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;


import com.gogCompany.factorsaz.R;


public class CreateFactorFragment extends Fragment implements ICreateFactorContract.CreateFactorView ,  View.OnClickListener{

    private static final String ARG_FACTOR_ID = "factor_id";
    private static final String ARG_PAGE_SIZE = "page_size";

    ICreateFactorContract.CreateFactorPresenter _createFactorPresenter;

    View _view;
    View _btnCancel;
    ProgressBar _progressBar;
    TextView _titleStatusProgress , _textNumProgress;

    long _factorId;
    String _pageSize;
    onClickButtons _onClickButtons;

    public static CreateFactorFragment newInstance(long factorId  ,  String pageSize) {
        CreateFactorFragment fragment = new CreateFactorFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_FACTOR_ID, factorId);
        args.putString(ARG_PAGE_SIZE, pageSize);
        fragment.setArguments(args);
        return fragment;
    }

    public void setOnClickButtons(onClickButtons onClickButtons) {
        _onClickButtons = onClickButtons;
    }


    public CreateFactorFragment() {}


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._factorId = getArguments().getLong(ARG_FACTOR_ID);
            this._pageSize = getArguments().getString(ARG_PAGE_SIZE);
        }
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_create_factor, container, false);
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
        _btnCancel = (View) _view.findViewById(R.id.button_createFactorFragment_btnCancel);
        _progressBar = (ProgressBar) _view.findViewById(R.id.progressBar_formFactorFragment);
        _titleStatusProgress = (TextView) _view.findViewById(R.id.textView_formFactorFragment_titleStatusProgress);
        _textNumProgress = (TextView) _view.findViewById(R.id.textView_formFactorFragment_textNumProgress);
    }

    private void preparationMVP() {
        _createFactorPresenter = new CreateFactorPresenter(getContext() , getActivity() , _factorId  , _pageSize);
        _createFactorPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnCancel.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_createFactorFragment_btnCancel:
                _onClickButtons.onClickCancel();
                break;
        }
    }

    @Override
    public void onGetValueProgress(int percent , String percentText , String msg) {
        _progressBar.setProgress(percent);
        _titleStatusProgress.setText(percentText);
        _titleStatusProgress.setText(msg);
    }

    @Override
    public void onFinishGetErrorProgress(String msgError) {
        _onClickButtons.onFinishFailedCreator(msgError);
    }

    @Override
    public void onFinishGetSuccessProgress(String resNum) {
        _onClickButtons.onFinishSuccessCreate(resNum);
    }


    @Override
    public void onDestroyView() {
        _createFactorPresenter.onDetach();
        super.onDestroyView();
    }



    //// ============================================================
    public interface onClickButtons{
        void onFinishSuccessCreate(String ResNum);
        void onFinishFailedCreator(String msg);
        void onClickCancel();
    }
}