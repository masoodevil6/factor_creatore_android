package com.gogCompany.factorsaz.RecyclerViews.Recyclers.RecyclersWithCarziLoading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Base.BasePagerRecyclerView;
import com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample.RecyclerViewItemFormSelected;
import com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading.ItemSubscribeViewHolder;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormSelectedModel;
import Retrofit.Models.Subscribes.SubscribesModel;

public class RecyclerViewItemSubscribe extends BasePagerRecyclerView<SubscribesModel, ItemSubscribeViewHolder> {

    OnClickItemSubscribe _onClickItemSubscribe;
    public RecyclerViewItemSubscribe(Context context , List<SubscribesModel> listData , OnClickItemSubscribe onClickItemSubscribe){
        super(context, listData, ItemSubscribeViewHolder.class);
        _onClickItemSubscribe = onClickItemSubscribe;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_subscribe , parent ,false);
        return  new ItemSubscribeViewHolder(view);
    }

    @Override
    public void prepareHolderItemData(@NonNull ItemSubscribeViewHolder holder, int position) {

        SubscribesModel itemSubscribe = _listData.get(position);

        holder._titleSubscribe.setText(itemSubscribe.getTitle());
        holder._describeSubscribe.loadDataWithBaseURL(null, itemSubscribe.getDescriptionHtml(), "text/html", "utf-8", null);
        holder._durationSubscribe.setText(itemSubscribe.getDurationText());

        if (itemSubscribe.getOffPrice() > 0){
            holder._formRealPriceSubscribe.setVisibility(View.VISIBLE);
        }
        else {
            holder._formRealPriceSubscribe.setVisibility(View.GONE);
        }

        if (itemSubscribe.getActive()){
            holder._titleActive.setVisibility(View.VISIBLE);
        }
        else{
            holder._titleActive.setVisibility(View.INVISIBLE);
        }

        holder._realPriceSubscribe.setText(itemSubscribe.getRealPriceText());
        holder._totalPriceSubscribe.setText(itemSubscribe.getTotalPriceText());

        holder._btnFormsSubscribe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemSubscribe.onClickShowForms(itemSubscribe.getSlug());
            }
        });


        List<FormSelectedModel> listForms = itemSubscribe.getForms();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(_context , LinearLayoutManager.HORIZONTAL , false);

        RecyclerViewItemFormSelected recyclerViewItemFormSelected = new RecyclerViewItemFormSelected(
                _context,
                listForms,
                new RecyclerViewItemFormSelected.OnClickItemForm() {
            @Override
            public void onClickImageForm(String imageSrc) {
                if (imageSrc != null && !imageSrc.equals("")){
                    _onClickItemSubscribe.onClickImageForm(imageSrc);
                }
            }
        });

        holder._ListForms.setLayoutManager(linearLayoutManager);
        holder._ListForms.setAdapter(recyclerViewItemFormSelected);
    }

    public interface OnClickItemSubscribe {
        void onClickShowForms(String subscribeSlug);
        void onClickImageForm(String imageSrc);
    }
}
