package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Online.OnlineFactorsFragment;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class ClientFragment extends Fragment implements ClientContract.ClientView  , View.OnClickListener{

    ClientContract.ClientPresenter _clientPresenter;

    TextView _titlePerson;
    LinearLayout _btnPersonPanel , _btnSubscribePanel  , _btnOrdersPanel ,
            _btnCommandsPanel , _btnTicketsPanel ,  _btnMessagePanel,
            _btnFactorsPanel , _btnImagesPanel ,
            _btnStoresPanel , _btnUnitPanel ,
            _btLogoutPanel ,
            _btnBuySubscribe , _btnAboutUs , _btnRules , _btnSite;

    View _view;


    OnGetFunc _onGetFunc;
    public static ClientFragment newInstance() {
        return new ClientFragment();
    }

    public void setOnGetFunc(OnGetFunc onGetFunc) {
        _onGetFunc = onGetFunc;
    }


    public ClientFragment() {}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view =  inflater.inflate(R.layout.fragment_client, container, false);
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
        _titlePerson = (TextView) _view.findViewById(R.id.textView_clientProfile_titlePerson);

        _btnPersonPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnPersonPanel);
        _btnSubscribePanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnSubscribePanel);
        _btnOrdersPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnOrdersPanel);
        _btnCommandsPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnCommandsPanel);
        _btnTicketsPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnTicketsPanel);
        _btnMessagePanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnMessagePanel);

        _btnFactorsPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnFactorsPanel);
        _btnImagesPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnImagesPanel);

        _btnStoresPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnStoresPanel);
        _btnUnitPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnUnitPanel);

        _btLogoutPanel = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btLogoutPanel);

        _btnBuySubscribe = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnBuySubscribe);
        _btnAboutUs = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnAboutUs);
        _btnRules = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnRules);
        _btnSite = (LinearLayout) _view.findViewById(R.id.cardView_clientProfile_btnSite);
    }

    private void preparationMVP() {
        _clientPresenter = new ClientPresenter(getContext() , getActivity() );
        _clientPresenter.onAttach(this);
    }

    private void actionPage() {
        _btnPersonPanel.setOnClickListener(this);
        _btnSubscribePanel.setOnClickListener(this);
        _btnOrdersPanel.setOnClickListener(this);
        _btnCommandsPanel.setOnClickListener(this);
        _btnTicketsPanel.setOnClickListener(this);
        _btnMessagePanel.setOnClickListener(this);

        _btnFactorsPanel.setOnClickListener(this);
        _btnImagesPanel.setOnClickListener(this);

        _btnStoresPanel.setOnClickListener(this);
        _btnUnitPanel.setOnClickListener(this);

        _btLogoutPanel.setOnClickListener(this);

        _btnBuySubscribe.setOnClickListener(this);
        _btnAboutUs.setOnClickListener(this);
        _btnRules.setOnClickListener(this);
        _btnSite.setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId){
            case R.id.cardView_clientProfile_btnPersonPanel:
                _onGetFunc.goToPanelFragment(Variables.profilePersonPanel);
                break;
            case R.id.cardView_clientProfile_btnSubscribePanel:
                _onGetFunc.goToPanelFragment(Variables.profileSubscribePanel);
                break;
            case R.id.cardView_clientProfile_btnOrdersPanel:
                _onGetFunc.goToPanelFragment(Variables.profileOrderPanel);
                break;
            case R.id.cardView_clientProfile_btnCommandsPanel:
                _onGetFunc.goToPanelFragment(Variables.profileCommandPanel);
                break;
            case R.id.cardView_clientProfile_btnTicketsPanel:
                _onGetFunc.goToPanelFragment(Variables.profileTicketPanel);
                break;
            case R.id.cardView_clientProfile_btnMessagePanel:
                _onGetFunc.goToPanelFragment(Variables.profileMessagePanel);
                break;


            case R.id.cardView_clientProfile_btnFactorsPanel:
                _onGetFunc.goToFactorsFragment();
                break;
            case R.id.cardView_clientProfile_btnImagesPanel:
                _onGetFunc.goToImageFragment();
                break;

            case R.id.cardView_clientProfile_btnStoresPanel:
                _onGetFunc.goToStoresFragment();
                break;
            case R.id.cardView_clientProfile_btnUnitPanel:
                _onGetFunc.goToUnitFragment();
                break;


            case R.id.cardView_clientProfile_btLogoutPanel:
                _onGetFunc.logoutFromPanel();
                break;


            case R.id.cardView_clientProfile_btnBuySubscribe:
                _onGetFunc.goToListSubscribe();
                break;
            case R.id.cardView_clientProfile_btnAboutUs:
                _onGetFunc.goToAboutUs();
                break;
            case R.id.cardView_clientProfile_btnRules:
                _onGetFunc.goToRules();
                break;
            case R.id.cardView_clientProfile_btnSite:
                _onGetFunc.goToSite();
                break;

        }
    }


    @Override
    public void getUserEmail(String userEmail) {
        _titlePerson.setText(userEmail);
    }





    @Override
    public void onDestroyView() {
        _clientPresenter.onDetach();
        super.onDestroyView();
    }


    ///// ================================

    public interface OnGetFunc {
        void goToPanelFragment(String panelName);
        void goToImageFragment();
        void goToFactorsFragment();
        void goToStoresFragment();
        void goToUnitFragment();
        void logoutFromPanel();

        void goToListSubscribe();
        void goToAboutUs();
        void goToRules();
        void goToSite();
    }

}