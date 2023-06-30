package com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

public class ItemCommentClientViewHolder extends RecyclerView.ViewHolder{
    public TextView _textClientNameComment , _textDateComment , _textApproved , _textBodyComment , _textAnswerBodyComment;
    public ImageView _iconDeleteComment;
    public CardView _layoutAnswer;
    public ItemCommentClientViewHolder(@NonNull View itemView) {
        super(itemView);
        _textClientNameComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemCommentClient_textClientNameComment);
        _textDateComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemCommentClient_textDateComment);
        _textApproved = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemCommentClient_textApproved);
        _iconDeleteComment = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemCommentClient_iconDeleteComment);
        _textBodyComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemCommentClient_textBodyComment);
        _layoutAnswer = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemCommentClient_layoutAnswer);
        _textAnswerBodyComment = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemCommentClient_textAnswerBodyComment);
    }
}