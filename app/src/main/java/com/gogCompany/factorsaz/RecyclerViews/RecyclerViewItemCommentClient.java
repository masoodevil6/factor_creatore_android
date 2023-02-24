package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.Comments.CommentModel;

public class RecyclerViewItemCommentClient extends RecyclerView.Adapter<RecyclerView.ViewHolder>{

    private final int VIEW_TYPE_ITEM_COMMENT_CLIENT = 0;
    private final int VIEW_TYPE_PROGRESS = 1;

    Context _context;
    List<CommentModel> _listComments;
    OnClickItemCommentClient _onClickItemCommentClient;
    public RecyclerViewItemCommentClient(Context context , List<CommentModel> listComments , OnClickItemCommentClient onClickItemCommentClient){
        _context = context;
        _listComments = listComments;
        _onClickItemCommentClient = onClickItemCommentClient;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_COMMENT_CLIENT) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_comment_client , parent ,false);
            return  new ItemCommentClientViewHolder(view);
        } else if (viewType == VIEW_TYPE_PROGRESS) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new ItemProgressViewHolder(view);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemCommentClientViewHolder) {
            prepareHolderItemCommentClient((ItemCommentClientViewHolder) holder, position);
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
            return VIEW_TYPE_ITEM_COMMENT_CLIENT;
        }
    }


    private void prepareHolderItemCommentClient(ItemCommentClientViewHolder holder, int position) {
        CommentModel itemComment = _listComments.get(position);

        holder._textClientNameComment.setText(itemComment.getUserFullName());
        holder._textDateComment.setText(itemComment.getCreatedAt());
        holder._textBodyComment.setText(itemComment.getBody());
        holder._textApproved.setText(itemComment.getApprovedTitle());

        int red = _context.getResources().getColor(R.color.red_danger);
        int green = _context.getResources().getColor(R.color.green_success);
        if (itemComment.getApproved() == 0){
            holder._textApproved.setTextColor(red);
        }
        else if (itemComment.getApproved() == 1){
            holder._textApproved.setTextColor(green);
        }

        if (itemComment.isAnswerExist()){
            holder._textAnswerBodyComment.setText(itemComment.getAnswerBody());
        }
        else {
            holder._layoutAnswer.setVisibility(View.GONE);
        }


        holder._iconDeleteComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemCommentClient.onClickDelete(itemComment.getId());
            }
        });
    }

    private void prepareHolderLoadingMoreData(ItemProgressViewHolder holder) {
    }

    public class ItemCommentClientViewHolder extends RecyclerView.ViewHolder{
        TextView _textClientNameComment , _textDateComment , _textApproved , _textBodyComment , _textAnswerBodyComment;
        ImageView _iconDeleteComment;
        CardView _layoutAnswer;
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

    public class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }



    public interface OnClickItemCommentClient {
        void onClickDelete(long commentId);
    }
}
