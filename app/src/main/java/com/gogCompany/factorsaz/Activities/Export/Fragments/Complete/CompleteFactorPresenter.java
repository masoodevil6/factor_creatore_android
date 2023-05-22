package com.gogCompany.factorsaz.Activities.Export.Fragments.Complete;

import android.app.Activity;
import android.content.Context;

import androidx.fragment.app.FragmentActivity;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.RequestRunTimePermission;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class CompleteFactorPresenter extends CompleteFactorModel implements ICompleteFactorContract.CompleteFactorPresenter {

    IntentBetweenActivity _intentBetweenActivity;
    RequestRunTimePermission _requestRunTimePermission;

    Context _context;
    Activity _activity;
    String _resNum;
    public CompleteFactorPresenter(Context context, Activity activity , String resNum) {
        super(context);
        _context = context;
        _activity = activity;
        _resNum = resNum;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _requestRunTimePermission = new RequestRunTimePermission(
                Variables.PERMISSION_STORAGE ,
                Variables.REQUEST_CODE_PERMISSION_STORAGE_FROM_FACTOR_FRAGMENT,
                context ,
                activity ,
                context.getString(R.string.Messages_titleGetPermissionStorage)
        );
    }

    @Override
    public void onAttach(ICompleteFactorContract.CompleteFactorView view) {
        _view = view;
    }

    @Override
    public void onRequestDownloadFactorCreated() {
        if (_view != null){
            onCheckExistPermissionStorage();
        }
    }

    public void onCheckExistPermissionStorage() {
        if (_view != null){
            if (_requestRunTimePermission.checkRequestExist()){
                doDownloadFactorFromResNum();
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (_view != null){
            if (_requestRunTimePermission.onRequestPermissionsResult(requestCode , permissions , grantResults )){
                doDownloadFactorFromResNum();
            }
        }
    }

    private void doDownloadFactorFromResNum(){
        if (_view != null){
            _intentBetweenActivity.startServiceDownloadFactor(_resNum);
        }
    }


    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
