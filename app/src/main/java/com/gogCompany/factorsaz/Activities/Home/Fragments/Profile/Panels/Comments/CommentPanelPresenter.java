package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.DialogConfirmDelete;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemComment;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemCommentClient;
import com.gogCompany.factorsaz.RecyclerViews.RecyclerViewItemSubscribe;

import java.util.List;

public class CommentPanelPresenter extends CommentPanelModel implements ICommentPanelContract.CommentPanelPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    CrazyLoading<RecyclerViewItemCommentClient> crazyLoading;
    DialogConfirmDelete _dialogConfirmDelete;

    Context _context;
    Activity _activity;
    RecyclerView _recyclerView;
    View _checkNet;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public CommentPanelPresenter(Context context , Activity activity , RecyclerView recyclerView , View checkNet) {
        super(context);
        _context = context;
        _activity = activity;
        _recyclerView = recyclerView;
        _checkNet = checkNet;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
        _dialogConfirmDelete = new DialogConfirmDelete(context);
    }

    @Override
    public void onAttach(ICommentPanelContract.CommentPanelView view) {
        _view = view;

        readyDataRecyclerView();
    }

    public void readyDataRecyclerView(){
        if (_view != null){
            _view.showListComments();

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
            crazyLoading = new CrazyLoading<RecyclerViewItemCommentClient>(_context, _checkNet, _recyclerView, linearLayoutManager, new CrazyLoading.OnGetStatusLoading<RecyclerViewItemCommentClient>() {
                @Override
                public void onGetDataResponse(int page, IPublicCallBackResponse publicCallBackResponse) {
                    setOnGetCommentsClient(page , publicCallBackResponse);
                }

                @Override
                public RecyclerViewItemCommentClient onReadyRecyclerViewItem(List data) {
                    return readyRecyclerViewItemCommentClient(data);
                }

                @Override
                public void onGetError(String msgError) {
                    _popUpWindowMassage.showMassage(msgError);
                }

                @Override
                public void onGetStatusExistRecordForFirst(boolean statusExist) {

                }

                @Override
                public void onErrorUnauthenticated(String errorMsg) {
                    _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                }
            });

        }
    }


    private RecyclerViewItemCommentClient readyRecyclerViewItemCommentClient(List listComments) {
        if (_view != null){
            if (listComments.size() == 0){
                _view.showNotExistComment();
            }
            else {
                _view.showListComments();
            }

            return new RecyclerViewItemCommentClient(_context, listComments, new RecyclerViewItemCommentClient.OnClickItemCommentClient() {
                @Override
                public void onClickDelete(long commentId) {
                    _dialogConfirmDelete.show( new DialogConfirmDelete.OnGetResultDeleteConfirm() {
                        @Override
                        public void doDelete() {
                            _dialogConfirmDelete.ShowLoadingDialog();
                            readyForDeleteCommentClient(commentId);
                        }
                    });
                }
            });

        }

        return null;
    }

    private void readyForDeleteCommentClient(long commentId) {
        if (_view != null){
            setOnDeleteCommentSelected(commentId, new OnDeleteCommentSelected() {
                @Override
                public void onSuccess(String msg) {
                    _dialogConfirmDelete.ShowButtonDialog();
                    _dialogConfirmDelete.DismisDialog();
                    _popUpWindowMassage.showMassage(msg);
                    readyDataRecyclerView();
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    _dialogConfirmDelete.ShowButtonDialog();
                    if (Unauthenticated){
                        _intentBetweenActivity.goToHomeActivityInLoginFragment(errorMsg , _activity);
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
                }
            });
        }
    }

    @Override
    public void onGoToAddCommentClient() {
        if (_view != null){
            _intentBetweenActivity.goToAddCommentActivity();
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }


}
