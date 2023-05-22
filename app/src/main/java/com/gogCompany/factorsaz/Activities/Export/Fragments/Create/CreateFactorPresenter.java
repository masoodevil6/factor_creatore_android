package com.gogCompany.factorsaz.Activities.Export.Fragments.Create;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.R;

import java.util.List;

import Public.Helpers;
import Room.Models.FactorModel;
import Room.Models.FactorProductModel;

public class CreateFactorPresenter extends CreateFactorModel implements ICreateFactorContract.CreateFactorPresenter {

    Context _context;
    Activity _activity;

    FactorModel _factor;
    List<FactorProductModel> _products;
    String _imageLogoEncoded;
    String _mohrLogoEncoded;

    long _factorId;
    String _pageSize;
    public CreateFactorPresenter(Context context, Activity activity , long factorId ,  String pageSize) {
        super(context);
        _context = context;
        _activity = activity;
        _factorId = factorId;
        _pageSize = pageSize;
    }

    @Override
    public void onAttach(ICreateFactorContract.CreateFactorView view) {
        _view = view;

        checkStatusInternet();
    }

    public void checkStatusInternet(){
        if (_view != null){
            setProgressValue(10 , _context.getString(R.string.text_exportActivity_textStatusInternet));
            if (Helpers.isInternetConnection(_context)){
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (_view != null){
                            checkStatusLoginClient();
                        }
                    }
                }, 200);
            }
            else {
                _view.onFinishGetErrorProgress(_context.getString(R.string.text_exportActivity_textErrorStatusInternet));
            }
        }
    }

    public void  checkStatusLoginClient(){
        if (_view != null){
            setProgressValue(20 , _context.getString(R.string.text_exportActivity_textStatusLogin));
            if (checkLoginClient()){
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (_view != null){
                            getDataFactorSelected();
                        }
                    }
                }, 200);
            }
            else {
                _view.onFinishGetErrorProgress(_context.getString(R.string.text_exportActivity_textErrorStatusLogin));
            }
        }
    }

    public void  getDataFactorSelected(){
        if (_view != null){
            setProgressValue(30 , _context.getString(R.string.text_exportActivity_textStatusFactor));
            setOnGetDataFactorSelected(_factorId, new OnGetDataFactorSelected() {
                @Override
                public void onGetFactorAndProduct(FactorModel factor, List<FactorProductModel> products) {
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (_view != null){
                                _factor = factor;
                                _products = products;
                                getImageLogoAndMohrFactor();
                            }
                        }
                    }, 200);
                }

                @Override
                public void onError(String errorMsg) {
                    _view.onFinishGetErrorProgress(_context.getString(R.string.text_exportActivity_textErrorStatusFactor));
                }
            });
        }
    }



    public void getImageLogoAndMohrFactor(){
        if (_view != null){
            try {
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (_view != null){
                            setProgressValue(40 , _context.getString(R.string.text_exportActivity_textStatusImageFactor));
                            String logoName = getLogoNameSaved();
                            Uri logoUri = Helpers.getPathFileMohrInAppImagesDirectory(_context , logoName);
                            if (logoUri != null){
                                _imageLogoEncoded = Helpers.convertImageToString(_context , logoUri);
                            }

                            setProgressValue(50 , _context.getString(R.string.text_exportActivity_textStatusImageFactor));
                            String mohrName = getMohrNameSaved();
                            Uri mohrUri = Helpers.getPathFileMohrInAppImagesDirectory(_context , mohrName);
                            if (mohrUri != null){
                                _mohrLogoEncoded = Helpers.convertImageToString(_context , mohrUri);
                            }

                            checkStatusFormSelected(_factor.getFormId());
                        }
                    }
                }, 200);
            }
            catch (Exception exception){
                _view.onFinishGetErrorProgress(_context.getString(R.string.text_exportActivity_textErrorStatusImageFactor));
            }
        }
    }




    public void checkStatusFormSelected(long formId){
        if (_view != null){
            setProgressValue(60 , _context.getString(R.string.text_exportActivity_textStatusForm));
            if (formId > 0) {
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (_view != null){
                            startCreateFactorSelected();
                        }
                    }
                }, 200);
            }
            else
            {
                _view.onFinishGetErrorProgress(_context.getString(R.string.text_exportActivity_textErrorStatusForm));
            }
        }
    }



    public void startCreateFactorSelected(){
        if (_view != null){
            setProgressValue(70 , _context.getString(R.string.text_exportActivity_textStatusRequestCreate));
            setOnFinishCreateFactor(_factor, _products, _imageLogoEncoded, _mohrLogoEncoded , _pageSize, new OnFinishCreateFactor() {
                @Override
                public void onSuccessFactorCreated(String resNum) {
                    setProgressValue(100 , _context.getString(R.string.text_exportActivity_textStatusSuccessRequestCreate));
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (_view != null){
                                _view.onFinishGetSuccessProgress(resNum);
                            }
                        }
                    }, 200);
                }

                @Override
                public void onError(String errorMsg) {
                    _view.onFinishGetErrorProgress(errorMsg);
                }
            });
        }
    }


    private void setProgressValue(int percent , String msg){
        if (_view != null){
            _view.onGetValueProgress(percent , percent+_context.getString(R.string.text_exportActivity_passPercentProgress) , msg);
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }
}
