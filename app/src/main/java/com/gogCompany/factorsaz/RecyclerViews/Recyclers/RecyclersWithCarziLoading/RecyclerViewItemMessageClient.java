package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemMessageViewHolder;

import java.util.List;

import Retrofit.Models.Messages.MessageModel;

public class RecyclerViewItemMessageClient extends BasePagerRecyclerView<MessageModel, ItemMessageViewHolder> {

    public RecyclerViewItemMessageClient(Context context ,  List<MessageModel> listData){
        super(context, listData, ItemMessageViewHolder.class);
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(_context).inflate(R.layout.recucler_view_item_message_client , parent ,false);
        return  new ItemMessageViewHolder(view);
    }


    @Override
    public void prepareHolderItemData(@NonNull ItemMessageViewHolder holder, int position) {
        MessageModel itemMessage = _listData.get(position);

        holder._titleMessage.setText(itemMessage.getTitle());
        holder._dateMessage.setText(itemMessage.getPersian_created_at());
        holder._textTicket.setText(itemMessage.getText());
        holder._titleStatusMessage.setText(itemMessage.getVisit_text());
        if (itemMessage.getVisit() == 1){
            holder._formTitleStatusMessage.setCardBackgroundColor(_context.getResources().getColor(R.color.white));
            holder._titleStatusMessage.setTextColor(_context.getResources().getColor(R.color.dark));
        }
        else {
            holder._formTitleStatusMessage.setCardBackgroundColor(_context.getResources().getColor(R.color.green_success));
            holder._titleStatusMessage.setTextColor(_context.getResources().getColor(R.color.white));
        }
    }


}
