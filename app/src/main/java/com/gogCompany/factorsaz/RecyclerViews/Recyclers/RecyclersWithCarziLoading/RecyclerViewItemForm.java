package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemFormViewHolder;
import com.squareup.picasso.Picasso;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;

public class RecyclerViewItemForm extends BasePagerRecyclerView<FormModel, ItemFormViewHolder> {


    OnClickItemForm _onClickItemForm;
    public RecyclerViewItemForm(Context context, List<FormModel> listData, OnClickItemForm onClickItemForm) {
        super(context, listData, ItemFormViewHolder.class);
        _onClickItemForm = onClickItemForm;
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_form , parent ,false);
        return  new ItemFormViewHolder(view);
    }

    public void prepareHolderItemData(@NonNull ItemFormViewHolder holder, int position) {
        FormModel itemForm = _listData.get(position);

        Picasso.with(_context).load(itemForm.getImages().getCurrentImageSource()).into(holder._imgSubscribe);
        holder._cardForm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemForm.onClickNewFactor(itemForm.getId());
            }
        });

        holder._gotoNewFactor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemForm.onClickNewFactor(itemForm.getId());
            }
        });

        holder._btnZoomImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemForm.onClickZoomForm(itemForm.getImages().getCurrentImageSource());
            }
        });
    }


    public interface OnClickItemForm {
        void onClickNewFactor(long formId);
        void onClickZoomForm(String formImageSrc);
    }

}
