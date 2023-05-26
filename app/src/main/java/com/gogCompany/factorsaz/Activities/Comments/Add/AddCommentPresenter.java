package com.gogCompany.factorsaz.Activities.Comments.Add;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.LoadingDataLayout;
import com.gogCompany.factorsaz.Publics.Views.ButtonSubmitData;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.R;

import Public.Helpers;

public class AddCommentPresenter extends AddCommentModel implements IAddCommentContract.AddCommentPresenter {

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    ButtonSubmitData _buttonSubmitComment;
    LoadingDataLayout _loadingDataLayout;

    Context _context;
    Activity _activity;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public AddCommentPresenter(Context context , Activity activity ,View checkNet , View layoutBtnSubmitComment) {
        super(context);
        _context = context;
        _activity = activity;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);

        _buttonSubmitComment = new ButtonSubmitData(
                layoutBtnSubmitComment,
                context.getString(R.string.button_addCommentActivity_btnSendComment),
                new ButtonSubmitData.OnClickButtonSubmit() {
                    @Override
                    public void onclick() {
                        _view.readyGetBodyCommentClient();
                    }
                });

        _loadingDataLayout =new LoadingDataLayout(context , checkNet);
    }

    @Override
    public void onAttach(IAddCommentContract.AddCommentView view) {
        _view = view;

        _loadingDataLayout.startLoadingData(new LoadingDataLayout.OnFinishCheckNetLoadingData() {
            @Override
            public void onFinish() {
                getFullNameClient();
            }
        });
    }

    private void getFullNameClient(){
        if (_view != null){
            _view.onHideFormSendComment();

            setOnGetFullNameClient(new OnGetFullNameClient() {
                @Override
                public void onGet(String fullName) {
                    _view.getFullNameClient(fullName);
                    _view.onShowFormSendComment();
                    _loadingDataLayout.finishLoadingData();
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(Helpers.getUnauthenticatedResponse(_context) , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _loadingDataLayout.showErrorLayout();
                }
            });
        }
    }

    @Override
    public void sendBodyCommentClient(String body) {
        if (_view != null){
            _buttonSubmitComment.showProgress();

            setOnSendBodyComment(body, new OnSendBodyComment() {
                @Override
                public void OnSuccess(String msg) {
                    _buttonSubmitComment.showButton();
                    _popUpWindowMassage.showMassage(msg);

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            _view.goToBackActivity();
                        }
                    }, 2500);
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(Helpers.getUnauthenticatedResponse(_context) , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                    _buttonSubmitComment.showButton();
                }
            });
        }
    }



    @Override
    public void goToHome() {
        if (_view != null){
            _intentBetweenActivity.goToHomeActivityWithFinishActivity(_activity);
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
