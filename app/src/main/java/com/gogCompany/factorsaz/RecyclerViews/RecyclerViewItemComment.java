package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.Publics.Interfaces.IOnCompleteResponse;
import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.Comments.ResultLikeOrDislikeComment;

public class RecyclerViewItemComment extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM_COMMENT = 0;
    private final int VIEW_TYPE_PROGRESS = 1;

    Context _context;
    List<CommentModel> _listComments;
    OnClickItemComment _onClickItemComment;
    public RecyclerViewItemComment(Context context , List<CommentModel> listComments , OnClickItemComment onClickItemComment){
        _context = context;
        _listComments = listComments;
        _onClickItemComment = onClickItemComment;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_COMMENT) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_comment , parent ,false);
            return  new ItemCommentViewHolder(view);
        } else if (viewType == VIEW_TYPE_PROGRESS) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new ItemProgressViewHolder(view);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemCommentViewHolder) {
            prepareHolderItemComment((ItemCommentViewHolder) holder, position);
        }
        else {
            prepareHolderLoadingMoreData((ItemProgressViewHolder) holder);
        }
    }

    @Override
    public int getItemCount() {
        if (_listComments == null){
            return 0;
        }
        else {
            return _listComments.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (_listComments.get(position) == null){
            return VIEW_TYPE_PROGRESS;
        }
        else {
            return VIEW_TYPE_ITEM_COMMENT;
        }
    }



    private void prepareHolderItemComment(ItemCommentViewHolder holder, int position) {
        CommentModel itemComment = _listComments.get(position);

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


    private void prepareHolderLoadingMoreData(ItemProgressViewHolder holder) {

    }


    public class ItemCommentViewHolder extends RecyclerView.ViewHolder{
        TextView _textClientNameComment , _textDateComment , _textNumLikeComment , _textBodyComment , _textAnswerBodyComment;
        ImageView _iconDislikeComment , _iconLikeComment;
        CardView _layoutAnswer;

        public ItemCommentViewHolder(@NonNull View itemView) {
            super(itemView);

            _textClientNameComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemComment_textClientNameComment);
            _textDateComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemComment_textDateComment);
            _textNumLikeComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemComment_textNumLikeComment);
            _iconDislikeComment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemComment_iconDislikeComment);
            _iconLikeComment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemComment_iconLikeComment);
            _textBodyComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemComment_textBodyComment);
            _layoutAnswer = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemComment_layoutAnswer);
            _textAnswerBodyComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemComment_textAnswerBodyComment);
        }
    }

    public class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }


    public interface OnClickItemComment {
        void onClickLike(long commentId , IOnCompleteResponse<ResultLikeOrDislikeComment> response);
        void onClickDislike(long commentId, IOnCompleteResponse<ResultLikeOrDislikeComment> response);
    }
}
