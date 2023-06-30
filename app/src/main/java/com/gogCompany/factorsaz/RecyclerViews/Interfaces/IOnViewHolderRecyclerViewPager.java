package com.gogCompany.factorsaz.RecyclerViews.Interfaces;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public interface IOnViewHolderRecyclerViewPager<VH  extends RecyclerView.ViewHolder> {
    abstract RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType);
    abstract void prepareHolderItemData(@NonNull VH holder, int position);
}
