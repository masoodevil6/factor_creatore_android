package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gogCompany.factorsaz.R;


public class ProfileFragment extends Fragment implements IProfileContract.ProfileView{

    IProfileContract.ProfilePresenter _profilePresenter;
    View _view;

    String _textErrorMsg="";
    OnGetFunc _onGetFunc;
    public ProfileFragment(String textErrorMsg , OnGetFunc onGetFunc) {
        _textErrorMsg = textErrorMsg;
        _onGetFunc = onGetFunc;
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_profile, container, false);
        return  _view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {

    }

    private void preparationMVP() {
        _profilePresenter = new ProfilePresenter(getContext() , getActivity() , getParentFragmentManager() , _textErrorMsg);
        _profilePresenter.onAttach(this);
    }

    private void actionPage() {

    }

    @Override
    public void onResume() {
        super.onResume();
        checkAttachFragment();
    }

    public void checkAttachFragment(){
        _textErrorMsg = "";
        if (_view != null){
            _profilePresenter.checkAttachFragment(_textErrorMsg);
        }
    }

    public void resetLoginFragment(String textErrorMsg){
        _textErrorMsg = textErrorMsg;
        if (_view != null){
            _profilePresenter.resetLoginFragment(textErrorMsg);
        }
    }


    @Override
    public void loginSuccessClient() {
        _onGetFunc.loginSuccessClient();
    }


    @Override
    public void onDestroyView() {
        _profilePresenter.onDetach();
        super.onDestroyView();
    }


    ///// ================================

    public interface OnGetFunc {
        void loginSuccessClient();
    }

}