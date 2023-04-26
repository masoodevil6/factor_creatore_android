package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Messages;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.gogCompany.factorsaz.R;

public class MessagesPanelFragment extends Fragment implements IMessagesPanelContract.MessagesPanelView , View.OnClickListener{

    IMessagesPanelContract.MessagesPanelPresenter _messagesPanelPresenter;

    View _checkNet , _layoutNotExistMessages;
    ImageView _iconBack;
    RecyclerView _listMessages;

    View _view;
    OnGetFunc _onGetFunc;
    public MessagesPanelFragment(OnGetFunc onGetFunc) {
        this._onGetFunc = onGetFunc;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_messages_panel, container, false);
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
        _checkNet = (View) _view.findViewById(R.id.layout_messagesPanelFragment_checkNet);
        _iconBack = (ImageView) _view.findViewById(R.id.imageView_messagesPanelFragment_iconBack);
        _layoutNotExistMessages = (View) _view.findViewById(R.id.frameLayout_messagesPanelFragment_layoutNotExistMessages);
        _listMessages = (RecyclerView) _view.findViewById(R.id.recyclerView_messagesPanelFragment_listMessages);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _messagesPanelPresenter = new MessagesPanelPresenter(getContext() , getActivity() , _checkNet , _listMessages);
        _messagesPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_messagesPanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
        }
    }


    @Override
    public void showNotExistComment() {
        _layoutNotExistMessages.setVisibility(View.VISIBLE);
        _listMessages.setVisibility(View.GONE);
    }

    @Override
    public void showListComments() {
        _layoutNotExistMessages.setVisibility(View.GONE);
        _listMessages.setVisibility(View.VISIBLE);
    }


    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }



    @Override
    public void onDestroyView() {
        _messagesPanelPresenter.onDetach();
        super.onDestroyView();
    }





    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }
}