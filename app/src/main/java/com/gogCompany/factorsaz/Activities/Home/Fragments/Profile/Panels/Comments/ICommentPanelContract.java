package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface ICommentPanelContract {

    interface CommentPanelView extends BaseView {
        void clientIsUnauthenticatedApp();

        void showNotExistComment();
        void showListComments();
    }

    interface CommentPanelPresenter extends BasePresenter<ICommentPanelContract.CommentPanelView> {
        void onGoToAddCommentClient();
        void readyDataRecyclerView();
    }

}
