package com.gogCompany.factorsaz.Activities.Export.Fragments.Complete;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Core.G;
import com.gogCompany.factorsaz.R;

public class CompleteFactorFragment extends Fragment  implements ICompleteFactorContract.CompleteFactorView ,  View.OnClickListener{

    private static final String ARG_MESSAGE_ERROR = "message_error";
    private static final String ARG_RES_NUM = "res_num";

    ICompleteFactorContract.CompleteFactorPresenter _completeFactorPresenter;

    View _view;
    Button _btnCancel , _btnDownload;
    TextView _textResNum , _textMsgError;
    LinearLayout _layoutMessage;

    String _msgError , _resNum;
    onClickButtons _onClickButtons;



    public static CompleteFactorFragment newInstance(String msgError ,String resNum) {
        CompleteFactorFragment fragment = new CompleteFactorFragment();
        Bundle args = new Bundle();
        args.putString(ARG_MESSAGE_ERROR, msgError);
        args.putString(ARG_RES_NUM, resNum);
        fragment.setArguments(args);
        return fragment;
    }

    public void setOnClickButtons(onClickButtons onClickButtons) {
        _onClickButtons = onClickButtons;
    }

    public CompleteFactorFragment() {}


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this._msgError = getArguments().getString(ARG_MESSAGE_ERROR);
            this._resNum = getArguments().getString(ARG_RES_NUM);
        }
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,   Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_complete_factor, container, false);
        return _view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        preparationView();
        actionPage();
    }



    private void castViews() {
        _btnCancel = (Button) _view.findViewById(R.id.button_completeFactorFragment_btnCancel);
        _btnDownload = (Button) _view.findViewById(R.id.button_completeFactorFragment_btnDownload);

        _layoutMessage = (LinearLayout) _view.findViewById(R.id.linearLayout_completeFactorFragment_layoutMessage);
        _textResNum = (TextView) _view.findViewById(R.id.textView_completeFactorFragment_textResNum);
        _textMsgError = (TextView) _view.findViewById(R.id.textView_completeFactorFragment_textMsgError);
    }

    private void preparationMVP() {
        _completeFactorPresenter = new CompleteFactorPresenter(getContext() , getActivity() , _view , _resNum);
        _completeFactorPresenter.onAttach(this);
    }

    private void preparationView() {
        if (!_msgError.equals("") && _resNum.equals("")){
            _btnDownload.setVisibility(View.GONE);
            _textResNum.setVisibility(View.GONE);

            _textMsgError.setText(_msgError);
        }
        else {
            G.refreshNewFactor = true;

            _layoutMessage.setVisibility(View.GONE);

            _textResNum.setText(getContext().getString(R.string.text_exportActivity_titleTextResNumResult) + " : " + _resNum);
        }
    }

    private void actionPage() {
        _btnCancel.setOnClickListener(this);
        _btnDownload.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.button_completeFactorFragment_btnCancel:
                _onClickButtons.onClickCancel();
                break;
            case R.id.button_completeFactorFragment_btnDownload:
                _completeFactorPresenter.onRequestDownloadFactorCreated();
                break;
        }
    }

    public void onRequestPermissionsResultFroStorageDownload(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults){
        _completeFactorPresenter.onRequestPermissionsResult(requestCode , permissions , grantResults);
    }

    @Override
    public void onDestroyView() {
        _completeFactorPresenter.onDetach();
        super.onDestroyView();
    }


    //// ============================================================
    public interface onClickButtons{
        void onClickCancel();
    }
}