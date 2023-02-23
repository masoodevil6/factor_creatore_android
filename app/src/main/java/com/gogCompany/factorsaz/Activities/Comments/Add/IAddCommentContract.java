package com.gogCompany.factorsaz.Activities.Comments.Add;

import com.gogCompany.factorsaz.Core.BasePresenter;
import com.gogCompany.factorsaz.Core.BaseView;

public interface IAddCommentContract {
    interface AddCommentView extends BaseView {
        void onHideFormSendComment();
        void getFullNameClient(String fullName);
        void onShowFormSendComment();

        void readyGetBodyCommentClient();
        void goToBackActivity();
    }

    interface AddCommentPresenter extends BasePresenter<IAddCommentContract.AddCommentView> {
        void goToHome();
        void sendBodyCommentClient(String body);
    }
}
