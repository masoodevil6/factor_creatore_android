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
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.squareup.picasso.Picasso;

import java.util.List;

import Retrofit.Models.AboutUs.SocialModel;

public class RecyclerViewItemSocial extends RecyclerView.Adapter<RecyclerViewItemSocial.ItemSocialViewHolder> {

    Context _context;
    List<SocialModel> _listSocial;
    OnClickItemSocial _onClickItemSocial;
    public RecyclerViewItemSocial(Context context , List<SocialModel> listSocial, OnClickItemSocial onClickItemSocial){
        _context = context;
        _listSocial = listSocial;
        _onClickItemSocial = onClickItemSocial;
    }

    @NonNull
    @Override
    public ItemSocialViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_social , parent , false);
        return new ItemSocialViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemSocialViewHolder holder, int position) {
        SocialModel itemSocial = _listSocial.get(position);

        switch (itemSocial.getSocial()) {
            case "Telegram":
                Picasso.with(_context).load(R.drawable.telegram).into(holder._imageSocial);
                break;
            case "Instagram":
                Picasso.with(_context).load(R.drawable.instagram).into(holder._imageSocial);
                break;
            case "Facebook":
                Picasso.with(_context).load(R.drawable.facebook).into(holder._imageSocial);
                break;
            case "Twitter":
                Picasso.with(_context).load(R.drawable.twitter).into(holder._imageSocial);
                break;
        }

        holder._itemSocial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemSocial.onClickSocial(itemSocial.getUrl());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listSocial.size();
    }

    public class ItemSocialViewHolder extends RecyclerView.ViewHolder{
        CardView _itemSocial;
        ImageView _imageSocial;
        public ItemSocialViewHolder(@NonNull View itemView) {
            super(itemView);
            _itemSocial = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemSocial_itemSocial);
            _imageSocial = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemSocial_imageSocial);
        }
    }

    public interface OnClickItemSocial{
        void onClickSocial(String url);
    }
}
