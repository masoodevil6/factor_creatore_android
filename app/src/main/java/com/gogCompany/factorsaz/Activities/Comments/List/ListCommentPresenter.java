package com.gogCompany.factorsaz.Activities.Comments.List;

import android.app.Activity;
import android.content.Context;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.IntentBetweenActivity;
import com.gogCompany.factorsaz.Publics.Interfaces.IOnCompleteResponse;
import com.gogCompany.factorsaz.Publics.Views.CrazyLoading;
import com.gogCompany.factorsaz.Publics.Views.IPublicCallBackResponse;
import com.gogCompany.factorsaz.Publics.Views.PopUpWindowMassage;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading.RecyclerViewItemComment;

import java.util.List;

import Public.Helpers;
import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.Comments.ResultLikeOrDislikeComment;

public class ListCommentPresenter extends ListCommentModel implements IListCommentContract.ListCommentPresenter{

    PopUpWindowMassage _popUpWindowMassage;
    IntentBetweenActivity _intentBetweenActivity;
    CrazyLoading<CommentModel , RecyclerViewItemComment> crazyLoading;

    Context _context;
    Activity _activity;
    View _checkNet;
    RecyclerView _recyclerView;
    public ListCommentPresenter(Context context , Activity activity ,View checkNet ,  RecyclerView recyclerView) {
        super(context);
        _context = context;
        _activity = activity;
        _checkNet = checkNet;
        _recyclerView = recyclerView;

        _intentBetweenActivity = IntentBetweenActivity.getInstance(_context);
        _popUpWindowMassage = new PopUpWindowMassage(_context);
    }

    @Override
    public void onAttach(IListCommentContract.ListCommentView view) {
        _view = view;

        onGetListComments();
    }

    private void onGetListComments() {
        if (_view != null){
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);

            crazyLoading = new CrazyLoading<CommentModel , RecyclerViewItemComment>(_context , _checkNet, _recyclerView , linearLayoutManager ,
                    new CrazyLoading.OnGetStatusLoading<CommentModel , RecyclerViewItemComment>() {
                        @Override
                        public void onGetDataResponse(int page, IPublicCallBackResponse<CommentModel> publicCallBackResponse) {
                            setOnGetComments(page , publicCallBackResponse);
                        }

                        @Override
                        public RecyclerViewItemComment onReadyRecyclerViewItem(List<CommentModel> data) {
                            return readyRecyclerViewItemComment(data);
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

                        }
                    });
        }
    }

    private RecyclerViewItemComment readyRecyclerViewItemComment(List<CommentModel> listComments) {
        if (_view != null){
            return new RecyclerViewItemComment(_context, listComments, new RecyclerViewItemComment.OnClickItemComment() {
                @Override
                public void onClickLike(long commentId, IOnCompleteResponse<ResultLikeOrDislikeComment> response) {
                    setLikeOrDislikeComment(commentId , 1 , response);
                }

                @Override
                public void onClickDislike(long commentId, IOnCompleteResponse<ResultLikeOrDislikeComment> response) {
                    setLikeOrDislikeComment(commentId , -1 , response);
                }
            });
        }
        return null;
    }

    private void setLikeOrDislikeComment(long commentId , int likeOrDislike , IOnCompleteResponse<ResultLikeOrDislikeComment> response){
        if (_view != null){
            setOnSetLikeOrDislikeComment(commentId, likeOrDislike, new OnSetLikeOrDislikeComment() {
                @Override
                public void onResult(ResultLikeOrDislikeComment result) {
                    response.onGetResponse(result);
                }

                @Override
                public void onError(String errorMsg, boolean Unauthenticated) {
                    if (Unauthenticated){
                        _popUpWindowMassage.showMassage(Helpers.getUnauthenticatedResponse(_context));
                    }
                    else {
                        _popUpWindowMassage.showMassage(errorMsg);
                    }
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
    public void goToAddCommentActivity() {
        if (_view != null){
            if (checkLoginClient()){
                _intentBetweenActivity.goToAddCommentActivity();
            }
            else {
                _intentBetweenActivity.goToHomeActivityInLoginFragment(Helpers.getUnauthenticatedResponse(_context) , _activity);
            }
        }
    }

    @Override
    public void onDetach() {
        if (_view != null){
            _view = null;
        }
    }



}
