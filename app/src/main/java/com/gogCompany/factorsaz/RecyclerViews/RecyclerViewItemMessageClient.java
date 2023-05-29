package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.Messages.MessageModel;
import Retrofit.Models.Subscribes.SubscribesModel;

public class RecyclerViewItemMessageClient extends RecyclerView.Adapter<RecyclerView.ViewHolder>{

    private final int VIEW_TYPE_ITEM_MESSAGE = 0;
    private final int VIEW_TYPE_PROGRESS = 1;

    Context _context;
    List<MessageModel> _listMessage;
    RecyclerViewItemSubscribe.OnClickItemSubscribe _onClickItemSubscribe;
    public RecyclerViewItemMessageClient(Context context ,  List<MessageModel> listMessage){
        _context = context;
        _listMessage = listMessage;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_MESSAGE) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recucler_view_item_message_client , parent ,false);
            return  new ItemMessageViewHolder(view);
        } else if (viewType == VIEW_TYPE_PROGRESS) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new ItemProgressViewHolder(view);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemMessageViewHolder) {
            prepareHolderItemMessage((ItemMessageViewHolder) holder, position);
        }
        else {
            prepareHolderLoadingMoreData((ItemProgressViewHolder) holder);
        }
    }


    private void prepareHolderItemMessage(ItemMessageViewHolder holder, int position) {
        MessageModel itemMessage = _listMessage.get(position);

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


    private void prepareHolderLoadingMoreData(ItemProgressViewHolder holder) {

    }


    @Override
    public int getItemCount() {
        if (_listMessage == null){
            return 0;
        }
        else {
            return _listMessage.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (_listMessage.get(position) == null){
            return VIEW_TYPE_PROGRESS;
        }
        else {
            return VIEW_TYPE_ITEM_MESSAGE;
        }
    }


    public class ItemMessageViewHolder extends RecyclerView.ViewHolder{

        TextView _titleMessage , _dateMessage , _titleStatusMessage , _textTicket;
        CardView _formTitleStatusMessage;

        public ItemMessageViewHolder(@NonNull View itemView) {
            super(itemView);

            _titleMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemMessageClient_titleMessage);
            _dateMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemMessageClient_dateMessage);
            _formTitleStatusMessage = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemMessageClient_formTitleStatusMessage);
            _titleStatusMessage = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemMessageClient_titleStatusMessage);
            _textTicket = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemTicketClient_textTicket);
        }
    }

    public class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

}
