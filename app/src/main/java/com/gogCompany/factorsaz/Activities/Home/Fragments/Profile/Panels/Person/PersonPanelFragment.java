package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;

import com.gogCompany.factorsaz.R;


public class PersonPanelFragment extends Fragment implements IPersonPanelContract.PersonPanelView , View.OnClickListener{

    IPersonPanelContract.PersonPanelPresenter _personPanelPresenter;

    View _view;

    ImageView _iconBack;
    FrameLayout _layoutProgressInfo;
    ScrollView _layoutInfoClient;
    EditText _clientName , _clientFamily;
    View _layoutBtnSubmitClient;

    OnGetFunc _onGetFunc;
    public PersonPanelFragment(OnGetFunc onGetFunc) {
        _onGetFunc = onGetFunc;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_person_panel, container, false);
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
        _iconBack = (ImageView)_view.findViewById(R.id.imageView_personPanelFragment_iconBack);

        _layoutProgressInfo = (FrameLayout) _view.findViewById(R.id.frameLayout_personPanelFragment_layoutProgressInfo);
        _layoutInfoClient = (ScrollView) _view.findViewById(R.id.scrollView_personPanelFragment_layoutInfoClient);

        _clientName = (EditText)_view.findViewById(R.id.editText_personPanelFragment_clientName);
        _clientFamily = (EditText)_view.findViewById(R.id.editText_personPanelFragment_clientFamily);
        _layoutBtnSubmitClient = (View)_view.findViewById(R.id.layout_personPanelFragment_layoutBtnSubmitClient);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _personPanelPresenter = new PersonPanelPresenter(getContext() , getActivity() , _layoutBtnSubmitClient);
        _personPanelPresenter.onAttach(this);
    }

    private void actionPage() {
        _iconBack.setOnClickListener(this);

    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_personPanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
        }
    }



    @Override
    public void getInfoClient(String clientName, String clientFamily) {
        _clientName.setText(clientName);
        _clientFamily.setText(clientFamily);
    }

    @Override
    public void readyForGetInfoClient() {
        _personPanelPresenter.setInfoClient(_clientName.getText().toString() , _clientFamily.getText().toString());
    }


    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
    }

    @Override
    public void startLoadingInfoClient() {
        _layoutProgressInfo.setVisibility(View.VISIBLE);
        _layoutInfoClient.setVisibility(View.GONE);

    }

    @Override
    public void endLoadingInfoClient() {
        _layoutProgressInfo.setVisibility(View.GONE);
        _layoutInfoClient.setVisibility(View.VISIBLE);
    }


    @Override
    public void onDestroyView() {
        _personPanelPresenter.onDetach();
        super.onDestroyView();
    }



    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }


}