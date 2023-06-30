package com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

public class ItemCommentViewHolder extends RecyclerView.ViewHolder{
    public TextView _textClientNameComment , _textDateComment , _textNumLikeComment , _textBodyComment , _textAnswerBodyComment;
    public ImageView _iconDislikeComment , _iconLikeComment;
    public CardView _layoutAnswer;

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