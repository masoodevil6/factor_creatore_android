package com.gogCompany.factorsaz.Activities.Export;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Complete.CompleteFactorFragment;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Create.CreateFactorFragment;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Form.FormFactorFragment;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Info.InfoFactorFragment;
import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.PublicCodeFragmentManager;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Public.Variables;

public class ExportPresenter extends ExportModel implements IExportContract.ExportPresenter {

    IExportContract.ExportView _view;
    IntentBetweenActivity _intentBetweenActivity;
    PopUpWindowMassage _popUpWindowMassage;

    PublicCodeFragmentManager _publicCodeFragmentManager;
    InfoFactorFragment _infoFactorFragment;
    FormFactorFragment _formFactorFragment;
    CreateFactorFragment _createFactorFragment;
    CompleteFactorFragment _completeFactorFragment;

    int _step = 0;

    Context _context;
    Context _activity;
    long _factorId;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public ExportPresenter(Context context , Activity activity, FragmentManager fragmentManager , long factorId) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _publicCodeFragmentManager = new PublicCodeFragmentManager(fragmentManager , R.id.frameLayout_exportActivity_formFragments);
    }

    @Override
    public void onAttach(IExportContract.ExportView view) {
        _view = view;

        preparationInfoFactorFragment();
    }


    private void preparationInfoFactorFragment() {
        _infoFactorFragment = new InfoFactorFragment(
                _factorId ,
                new InfoFactorFragment.onClickButtons() {
                    @Override
                    public void onClickGoNext() {
                        preparationFormFactorFragment();
                    }

                    @Override
                    public void onClickCancel() {
                        _view.cancelExportFactor();
                    }
                });
        _publicCodeFragmentManager.commitFragment(_infoFactorFragment);
        _step = 1;
        showTabSelected();
    }

    private void preparationFormFactorFragment() {
        _formFactorFragment = new FormFactorFragment(
                _factorId ,
                new FormFactorFragment.onClickButtons() {
                    @Override
                    public void onGetNotActiveForm(long formId) {
                        _intentBetweenActivity.goToInfoFormActivity(formId);
                    }

                    @Override
                    public void onClickGoNext(String pageTitle , long formId) {
                        preparationCreateFactorFragment(pageTitle , formId);
                    }

                    @Override
                    public void onClickGoBack(boolean unauthenticated) {
                        if (unauthenticated){
                            onBackPressed();
                            _publicCodeFragmentManager.deleteBackStackFragment(Variables.BACK_STACK_CHOOSE_FORM_FACTOR);
                        }
                        else {
                            _intentBetweenActivity.goToLoginActivity();
                        }
                    }
                });
        _publicCodeFragmentManager.commitFragment(_formFactorFragment , Variables.BACK_STACK_CHOOSE_FORM_FACTOR);
        _step = 2;
        showTabSelected();
    }

    private void preparationCreateFactorFragment(String pageTitle , long formId) {
        _createFactorFragment = new CreateFactorFragment(_factorId, formId, pageTitle, new CreateFactorFragment.onClickButtons() {
            @Override
            public void onFinishFactorCreator(String ResNum , String msg) {

            }

            @Override
            public void onClickCancel() {

            }
        });
        _publicCodeFragmentManager.commitFragment(_createFactorFragment);
        _step = 3;
        showTabSelected();
    }

    private void preparationCompleteFactorFragment() {
        _completeFactorFragment = new CompleteFactorFragment();
        _publicCodeFragmentManager.commitFragment(_completeFactorFragment);
        _step = 4;
        showTabSelected();
    }

    @Override
    public void onBackPressed() {
        if (_step == 2){
            _step--;
            showTabSelected();
        }
    }


    public void showTabSelected() {
        int white = _context.getResources().getColor(R.color.white);
        int grey = _context.getResources().getColor(R.color.black);
        int blue = _context.getResources().getColor(R.color.lightBlue_500);

        _view.getDataStepFragment(_step , white , grey , blue);
    }

    @Override
    public void onDetach() {
        _view = null;
    }


}
