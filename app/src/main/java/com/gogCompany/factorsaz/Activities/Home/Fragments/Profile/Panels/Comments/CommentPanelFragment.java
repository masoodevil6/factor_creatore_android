package com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Comments;

import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.gogCompany.factorsaz.Activities.Home.Fragments.Profile.Panels.Person.PersonPanelPresenter;
import com.gogCompany.factorsaz.R;


public class CommentPanelFragment extends Fragment implements ICommentPanelContract.CommentPanelView  , View.OnClickListener{

    ICommentPanelContract.CommentPanelPresenter _commentPanelPresenter;
    View _view;


    ImageView _iconBack;
    Button _btnGoToAddComment;
    FrameLayout _layoutNotExistComment;
    RecyclerView _listComments;
    View _checkNet;

    OnGetFunc _onGetFunc;
    public CommentPanelFragment(OnGetFunc onGetFunc) {
        _onGetFunc = onGetFunc;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        _view = inflater.inflate(R.layout.fragment_comment_panel, container, false);
        return _view;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        castViews();
        preparationMVP();
        actionPage();
    }

    private void castViews() {
        _iconBack = (ImageView) _view.findViewById(R.id.imageView_commentPanelFragment_iconBack);
        _btnGoToAddComment = (Button) _view.findViewById(R.id.button_commentPanelFragment_btnGoToAddComment);
        _layoutNotExistComment = (FrameLayout) _view.findViewById(R.id.frameLayout_commentPanelFragment_layoutNotExistComment);
        _listComments = (RecyclerView) _view.findViewById(R.id.recyclerView_commentPanelFragment_listComments);
        _checkNet = (View) _view.findViewById(R.id.layout_commentPanelFragment_checkNet);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void preparationMVP() {
        _commentPanelPresenter = new CommentPanelPresenter(getContext() , getActivity(), _listComments ,  _checkNet);
        _commentPanelPresenter.onAttach(this);
    }



    private void actionPage() {
        _iconBack.setOnClickListener(this);
        _btnGoToAddComment.setOnClickListener(this);
    }

    @Override
    public void onResume() {
        super.onResume();

        _commentPanelPresenter.readyDataRecyclerView();
    }

    @Override
    public void onClick(View v) {
        int itemId = v.getId();
        switch (itemId) {
            case R.id.imageView_commentPanelFragment_iconBack:
                getActivity().onBackPressed();
                break;
            case R.id.button_commentPanelFragment_btnGoToAddComment:
                _commentPanelPresenter.onGoToAddCommentClient();
                break;
        }
    }

    @Override
    public void clientIsUnauthenticatedApp() {
        _onGetFunc.clientIsUnauthenticatedApp();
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
    public void onDestroyView() {
        _commentPanelPresenter.onDetach();
        super.onDestroyView();
    }




    //// =================================
    public interface OnGetFunc {
        void clientIsUnauthenticatedApp();
    }

}