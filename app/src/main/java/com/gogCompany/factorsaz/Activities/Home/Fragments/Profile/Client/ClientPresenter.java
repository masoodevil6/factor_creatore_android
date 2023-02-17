package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Client;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentManager;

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
    }

    @Override
    public void onDetach() {
        _view = null;
    }
}
