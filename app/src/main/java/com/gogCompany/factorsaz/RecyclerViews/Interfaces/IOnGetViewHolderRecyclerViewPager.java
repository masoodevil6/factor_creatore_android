package com.gogCompany.factorsaz.RecyclerViews.Interfaces;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public interface IOnGetViewHolderRecyclerViewPager<VH  extends RecyclerView.ViewHolder> {
    void prepareHolderItemData(@NonNull VH holder, int position);
}
