package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Retrofit.Models.Comments.CommentModel;
import Retrofit.Models.Orders.OrderBasketModel;

public class RecyclerViewItemBasket extends RecyclerView.Adapter<RecyclerViewItemBasket.ItemBasketViewHolder> {

    Context _context;
    List<OrderBasketModel> _listOrderBasket;
    OnClickItemBasket _onClickItemBasket=null;

    public RecyclerViewItemBasket(Context context , List<OrderBasketModel> listOrderBasket , OnClickItemBasket onClickItemBasket ){
        this._context = context;
        this._listOrderBasket = listOrderBasket;
        this._onClickItemBasket = onClickItemBasket;
    }

    public RecyclerViewItemBasket(Context context , List<OrderBasketModel> listOrderBasket){
        this._context = context;
        this._listOrderBasket = listOrderBasket;
    }




    @NonNull
    @Override
    public ItemBasketViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_basket , parent ,false);
        return new ItemBasketViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemBasketViewHolder holder, int position) {
        OrderBasketModel itemBasket = _listOrderBasket.get(position);

        String row = String.valueOf(position+1);
        holder._textRowBasket.setText(row);
        holder._textTitleBasket.setText(itemBasket.getItemName());
        holder._textOffPrice.setText(itemBasket.getItemPriceText());
        holder._textTotalPrice.setText(itemBasket.getItemTotalPriceTextPass());

        RecyclerViewItemDescriptionBasket recyclerViewItemDescriptionBasket = new RecyclerViewItemDescriptionBasket(_context , itemBasket.getItemDescription());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.VERTICAL , false);
        holder._listDescription.setLayoutManager(linearLayoutManager);
        holder._listDescription.setAdapter(recyclerViewItemDescriptionBasket);

        if (_onClickItemBasket!=null){
            holder._btnDeleteBasket.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    _onClickItemBasket.onClickDelete(itemBasket.getItemId());
                }
            });
        }
        else {
            holder._btnDeleteBasket.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return _listOrderBasket.size();
    }

    public class ItemBasketViewHolder extends RecyclerView.ViewHolder{

        TextView _textRowBasket , _textTitleBasket , _textOffPrice , _textTotalPrice;
        RecyclerView _listDescription;
        CardView _btnDeleteBasket;

        public ItemBasketViewHolder(@NonNull View itemView) {
            super(itemView);

            _textRowBasket = (TextView)itemView.findViewById(R.id.textView_recyclerViewItemBasket_textRowBasket);
            _textTitleBasket = (TextView)itemView.findViewById(R.id.textView_recyclerViewItemBasket_textTitleBasket);
            _textOffPrice = (TextView)itemView.findViewById(R.id.textView_recyclerViewItemBasket_textOffPrice);
            _textTotalPrice = (TextView)itemView.findViewById(R.id.textView_recyclerViewItemBasket_textTotalPrice);
            _listDescription = (RecyclerView) itemView.findViewById(R.id.recyclerView_recyclerViewItemBasket_listDescription);
            _btnDeleteBasket = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemBasket_btnDeleteBasket);
        }
    }

    public interface OnClickItemBasket{
        void onClickDelete(long itemBasketId);
    }

}
