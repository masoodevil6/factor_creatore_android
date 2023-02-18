package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class ClientPresenter extends ClientModel implements ClientContract.ClientPresenter {

    Context _context;
    Activity _activity;
    public ClientPresenter(Context context , Activity activity) {
        super(context);
        _context = context;
        _activity = activity;
    }

    @Override
    public void onAttach(ClientContract.ClientView view) {
        _view = view;

        _view.getUserEmail(getClientEmailConnected());
    }

    @Override
    public void goToPanelClient(String panelName) {
        switch (panelName){
            case Variables.profilePersonPanel:
                preparationPersonPanelFragment();
                break;
            case Variables.profileSubscribePanel:
                preparationSubscribePanelFragment();
                break;
            case Variables.profileTicketPanel:
                preparationTicketPanelFragment();
                break;
            case Variables.profileCommandPanel:
                preparationCommentPanelFragment();
                break;
        }
    }


    private void preparationPersonPanelFragment(){

    }

    private void preparationSubscribePanelFragment(){

    }

    private void preparationTicketPanelFragment(){

    }

    private void preparationCommentPanelFragment(){

    }


    @Override
    public void onDetach() {
        _view = null;
    }


}
