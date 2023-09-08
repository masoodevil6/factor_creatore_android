package com.gogCompany.factorsaz.Activities.Export;

import android.app.Activity;
import android.content.Context;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;

import com.gogCompany.factorsaz.Activities.Export.Fragments.Complete.CompleteFactorFragment;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Create.CreateFactorFragment;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Form.FormFactorFragment;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Info.InfoFactorFragment;
import com.gogCompany.factorsaz.Activities.Export.Fragments.Page.PageFormFragment;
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
    PageFormFragment _pageFormFragment;
    CreateFactorFragment _createFactorFragment;
    CompleteFactorFragment _completeFactorFragment;

    int _step = 0;

    Context _context;
    Activity _activity;
    long _factorId;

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
        if (_view != null){
            _infoFactorFragment = InfoFactorFragment.newInstance(_factorId);
            _infoFactorFragment.setOnClickButtons(new InfoFactorFragment.onClickButtons() {
                @Override
                public void onClickGoNext() {
                    preparationFormFactorFragment();
                }

                @Override
                public void onGetErrorMsg(String msgError) {
                    _popUpWindowMassage.showMassage(msgError);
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
    }

    private void preparationFormFactorFragment() {
        if (_view != null){
            _formFactorFragment = FormFactorFragment.newInstance(_factorId);
            _formFactorFragment.setOnClickButtons(new FormFactorFragment.onClickButtons() {
                @Override
                public void onClickGoNext(long formId) {
                    preparationSelectPageFormFragment(formId);
                }

                @Override
                public void onGetErrorMsg(String msgError) {
                    _popUpWindowMassage.showMassage(msgError);
                }

                @Override
                public void onClickGoBack() {
                    onBackPressed();
                    _publicCodeFragmentManager.deleteBackStackFragment(Variables.BACK_STACK_CHOOSE_FORM_FACTOR);
                }

                @Override
                public void unauthenticatedFinishLoadingData() {
                    _intentBetweenActivity.goToHomeActivityInLoginFragment(_context.getString(R.string.Errors_notNotLoginForCreateFactor) , _activity);
                }
            });
            _publicCodeFragmentManager.commitFragment(_formFactorFragment , Variables.BACK_STACK_CHOOSE_FORM_FACTOR);
            _step = 2;
            showTabSelected();
        }
    }

    private void preparationSelectPageFormFragment(long formId){
        _pageFormFragment = PageFormFragment.newInstance(_factorId, formId);
        _pageFormFragment.setOnClickButtons( new PageFormFragment.onClickButtons() {
            @Override
            public void onGetNotActiveForm(String subscribeSlug) {
                _intentBetweenActivity.goToInfoSubscribeActivity(subscribeSlug);
            }

            @Override
            public void onClickGoNext(String pageTitle, long formId) {
                preparationCreateFactorFragment(pageTitle , formId);
            }

            @Override
            public void onGetErrorMsg(String msgError) {
                _popUpWindowMassage.showMassage(msgError);
            }

            @Override
            public void onClickGoBack(boolean unauthenticated) {
                if (unauthenticated){
                    onBackPressed();
                    _publicCodeFragmentManager.deleteBackStackFragment(Variables.BACK_STACK_CHOOSE_PAGE_FORM_FACTOR);
                }
                else {
                    _intentBetweenActivity.goToHomeActivityInLoginFragment(_context.getString(R.string.Errors_notNotLoginForCreateFactor) , _activity);
                }
            }
        });
        _publicCodeFragmentManager.commitFragment(_pageFormFragment , Variables.BACK_STACK_CHOOSE_PAGE_FORM_FACTOR);
        _step = 3;
        showTabSelected();
    }

    private void preparationCreateFactorFragment(String pageTitle , long formId) {
        if (_view != null){
            _createFactorFragment = CreateFactorFragment.newInstance(_factorId, pageTitle);
            _createFactorFragment.setOnClickButtons(new CreateFactorFragment.onClickButtons() {
                @Override
                public void onFinishSuccessCreate(String ResNum) {
                    preparationCompleteFactorFragment("" , ResNum);
                }

                @Override
                public void onFinishFailedCreator(String msg) {
                    preparationCompleteFactorFragment(msg , "");
                }

                @Override
                public void onClickCancel() {
                    closeActivity(true);
                }
            });
            _publicCodeFragmentManager.commitFragment(_createFactorFragment);
            _step = 4;
            showTabSelected();
        }
    }

    private void preparationCompleteFactorFragment(String msgError , String resNum) {
        if (_view != null){
            _completeFactorFragment = CompleteFactorFragment.newInstance(msgError, resNum);
            _completeFactorFragment.setOnClickButtons(new CompleteFactorFragment.onClickButtons() {
                @Override
                public void onClickCancel() {
                    closeActivity(false);
                }
            });
            _publicCodeFragmentManager.commitFragment(_completeFactorFragment);
            _step = 5;
            showTabSelected();
        }
    }

    @Override
    public boolean onBackPressed() {
        if (_view != null){
            if (_step == 2 || _step == 3){
                _step--;
                showTabSelected();
                return true;
            }
            else {
                closeActivity(true);
                return false;
            }
        }
        return false;
    }

    @Override
    public void onRequestPermissionsResultInFragmentCompleteFactor(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (_view != null){
            if (_completeFactorFragment != null){
                _completeFactorFragment.onRequestPermissionsResultFroStorageDownload(requestCode , permissions , grantResults);
            }
        }
    }

    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity );
        }
    }


    private void closeActivity(boolean withError){
        if (_view != null){
            _intentBetweenActivity.goBackFromExportActivityForResult(_activity , withError);
        }
    }


    public void showTabSelected() {
        if (_view != null){
            int white = _context.getResources().getColor(R.color.white);
            int grey = _context.getResources().getColor(R.color.black);
            int blue = _context.getResources().getColor(R.color.lightBlue_500);

            _view.getDataStepFragment(_step , white , grey , blue);
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
