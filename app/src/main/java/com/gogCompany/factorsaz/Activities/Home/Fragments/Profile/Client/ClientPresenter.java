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
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
