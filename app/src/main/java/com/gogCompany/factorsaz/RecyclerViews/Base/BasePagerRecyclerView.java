package com.gogCompany.factorsaz.RecyclerViews.Base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.gogCompany.factorsaz.RecyclerViews.Interfaces.IOnViewHolderRecyclerViewPager;
import com.gogCompany.factorsaz.RecyclerViews.Interfaces.IRecyclerViewPager;

import java.util.ArrayList;
import java.util.List;


public abstract class BasePagerRecyclerView<T ,VH extends RecyclerView.ViewHolder>
        extends RecyclerView.Adapter<RecyclerView.ViewHolder>
        implements IOnViewHolderRecyclerViewPager<VH> , IRecyclerViewPager {

    private final int VIEW_TYPE_ITEM_DATA = 0;
    private final int VIEW_TYPE_PROGRESS = 1;


    protected Context _context;
    protected List<T> _listData;
    Class<VH> _viewHolderClass;

    public BasePagerRecyclerView(Context context , List<T> listData , Class<VH> viewHolderClass) {
        this._context = context;
        this._listData = listData;
        this._viewHolderClass = viewHolderClass;
    }




    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)  {
        if (viewType == VIEW_TYPE_ITEM_DATA) {
            return onCreateViewHolderItemData(parent, viewType);
        }
        else{
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new ItemProgressViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if ( _viewHolderClass.isAssignableFrom(holder.getClass())) {
            prepareHolderItemData((VH) holder, position);
        }
        else if (holder instanceof ItemProgressViewHolder) {
            prepareHolderLoadingMoreData((ItemProgressViewHolder) holder);
        }
    }


    @Override
    public abstract RecyclerView.ViewHolder onCreateViewHolderItemData(@NonNull ViewGroup parent, int viewType);
    @Override
    public abstract void prepareHolderItemData(@NonNull VH holder, int position);


    private void prepareHolderLoadingMoreData(ItemProgressViewHolder holder) {

    }

    @Override
    public int getItemCount() {
        if (_listData == null){
            return 0;
        }
        else {
            return _listData.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (_listData.get(position) == null){
            return VIEW_TYPE_PROGRESS;
        }
        else {
            return VIEW_TYPE_ITEM_DATA;
        }
    }

    @Override
    public void resetRecyclerView() {
        _listData = new ArrayList<>();
        notifyDataSetChanged();
    }



    public static class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

}
