package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemCommentClientViewHolder;

import java.util.List;

import Retrofit.Models.Comments.CommentModel;

public class RecyclerViewItemCommentClient
        extends BasePagerRecyclerView<CommentModel, ItemCommentClientViewHolder> {


    OnClickItemCommentClient _onClickItemCommentClient;
    public RecyclerViewItemCommentClient(Context context , List<CommentModel> listData , OnClickItemCommentClient onClickItemCommentClient){
        super(context, listData, ItemCommentClientViewHolder.class);

        _onClickItemCommentClient = onClickItemCommentClient;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_comment_client , parent ,false);
        return  new ItemCommentClientViewHolder(view);
    }

    @Override
    public void prepareHolderItemData(@NonNull ItemCommentClientViewHolder holder, int position) {
        CommentModel itemComment = _listData.get(position);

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


    public interface OnClickItemCommentClient {
        void onClickDelete(long commentId);
    }
}
