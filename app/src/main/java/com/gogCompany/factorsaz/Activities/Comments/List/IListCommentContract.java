package com.gogCompany.factorsaz.Activities.Comments.List;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IListCommentContract {

    interface ListCommentView extends BaseView {

    }

    interface ListCommentPresenter extends BasePresenter<IListCommentContract.ListCommentView> {
        void goToHome();
        void goToAddCommentActivity();
    }

}
