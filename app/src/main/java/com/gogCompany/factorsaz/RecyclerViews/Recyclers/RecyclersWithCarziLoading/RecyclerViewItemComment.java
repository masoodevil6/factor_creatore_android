package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.Interfaces.IOnCompleteResponse;
import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemCommentViewHolder;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemPurchaseViewHolder;

import java.util.List;

import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.Comments.ResultLikeOrDislikeComment;

public class RecyclerViewItemComment extends BasePagerRecyclerView<CommentModel, ItemCommentViewHolder> {


    OnClickItemComment _onClickItemComment;
    public RecyclerViewItemComment(Context context, List<CommentModel> listData, OnClickItemComment onClickItemComment) {
        super(context, listData, ItemCommentViewHolder.class);
        _onClickItemComment = onClickItemComment;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_comment , parent ,false);
        return new ItemPurchaseViewHolder(view);
    }

    @Override
    public void prepareHolderItemData(@NonNull ItemCommentViewHolder holder, int position) {
        CommentModel itemComment = _listData.get(position);

        holder._textClientNameComment.setText(itemComment.getUserFullName());
        holder._textDateComment.setText(itemComment.getCreatedAt());
        holder._textBodyComment.setText(itemComment.getBody());

        setStatusLikeOrDislikeComment(holder , itemComment.getLikeOrDislike() , itemComment.getCountLike());

        holder._iconLikeComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemComment.onClickLike(itemComment.getId(), new IOnCompleteResponse<ResultLikeOrDislikeComment>() {
                    @Override
                    public void onGetResponse(ResultLikeOrDislikeComment result) {
                        setStatusLikeOrDislikeComment(holder , result.getLikeOrDislike() , result.getCount());
                    }
                });
            }
        });

        holder._iconDislikeComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemComment.onClickDislike(itemComment.getId(), new IOnCompleteResponse<ResultLikeOrDislikeComment>() {
                    @Override
                    public void onGetResponse(ResultLikeOrDislikeComment result) {
                        setStatusLikeOrDislikeComment(holder , result.getLikeOrDislike() , result.getCount());
                    }
                });
            }
        });

        if (itemComment.isAnswerExist()){
            holder._textAnswerBodyComment.setText(itemComment.getAnswerBody());
        }
        else {
            holder._layoutAnswer.setVisibility(View.GONE);
        }
    }

    private void setStatusLikeOrDislikeComment(ItemCommentViewHolder holder ,long likeOrDislike , long countLike){
        Drawable iconLikeOn = ContextCompat.getDrawable(_context, R.drawable.icon_like_on_comment_orange);
        Drawable iconLikeOff = ContextCompat.getDrawable(_context, R.drawable.icon_like_off_comment_white);
        Drawable iconDisLikeOn = ContextCompat.getDrawable(_context, R.drawable.icon_dislike_on_comment_orange);
        Drawable iconDisLikeOff = ContextCompat.getDrawable(_context, R.drawable.icon_dislike_off_comment_white);

        holder._iconLikeComment.setImageDrawable(iconLikeOff);
        holder._iconDislikeComment.setImageDrawable(iconDisLikeOff);

        if (likeOrDislike == 1){
            holder._iconLikeComment.setImageDrawable(iconLikeOn);
        }
        else if (likeOrDislike == -1){
            holder._iconDislikeComment.setImageDrawable(iconDisLikeOn);
        }

        if (countLike > 0){
            holder._textNumLikeComment.setText("+"+ countLike);
        }
        else {
            holder._textNumLikeComment.setText(String.valueOf(countLike));
        }

    }

    public interface OnClickItemComment {
        void onClickLike(long commentId , IOnCompleteResponse<ResultLikeOrDislikeComment> response);
        void onClickDislike(long commentId, IOnCompleteResponse<ResultLikeOrDislikeComment> response);
    }

}
