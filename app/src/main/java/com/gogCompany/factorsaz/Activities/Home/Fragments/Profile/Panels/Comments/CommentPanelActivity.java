package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.gogCompany.factorsaz.R;

public class CommentPanelActivity extends AppCompatActivity implements ICommentPanelContract.CommentPanelView  , View.OnClickListener{

    ICommentPanelContract.CommentPanelPresenter _commentPanelPresenter;

    ImageView _iconBack;
    Button _btnGoToAddComment;
    FrameLayout _layoutNotExistComment;
    RecyclerView _listComments;
    View _checkNet;


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comment_panel);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _iconBack = (ImageView) findViewById(R.id.imageView_commentPanelActivity_iconBack);
        _btnGoToAddComment = (Button) findViewById(R.id.button_commentPanelActivity_btnGoToAddComment);
        _layoutNotExistComment = (FrameLayout) findViewById(R.id.frameLayout_commentPanelActivity_layoutNotExistComment);
        _listComments = (RecyclerView) findViewById(R.id.recyclerView_commentPanelActivity_listComments);
        _checkNet = (View) findViewById(R.id.layout_commentPanelActivity_checkNet);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _commentPanelPresenter = new CommentPanelPresenter(CommentPanelActivity.this , this , _listComments ,  _checkNet);
        _commentPanelPresenter.onAttach(this);
    }



    private void actionPage() {
        _iconBack.setOnClickListener(this);
        _btnGoToAddComment.setOnClickListener(this);
    }



    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_commentPanelActivity_iconBack:
                onBackPressed();
                break;
            case R.id.button_commentPanelActivity_btnGoToAddComment:
                _commentPanelPresenter.onGoToAddCommentClient();
                break;
        }
    }



    @Override
    public void showNotExistComment() {
        _layoutNotExistComment.setVisibility(View.VISIBLE);
        _listComments.setVisibility(View.GONE);
    }

    @Override
    public void showListComments() {
        _layoutNotExistComment.setVisibility(View.GONE);
        _listComments.setVisibility(View.VISIBLE);
    }


    @Override
    public void onDestroy() {
        _commentPanelPresenter.onDetach();
        super.onDestroy();
    }


}