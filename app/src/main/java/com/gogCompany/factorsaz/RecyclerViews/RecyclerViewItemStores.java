package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.List;

import Room.Models.UserStoreModel;

public class RecyclerViewItemStores extends RecyclerView.Adapter<RecyclerViewItemStores.ItemStoreViewHolder> {

    private Context _context;
    private List<UserStoreModel> _listStores;
    private OnClickItemStore _onClickItemStore;

    public RecyclerViewItemStores(Context context ,List<UserStoreModel> listStores , OnClickItemStore onClickItemStore){
        _context = context;
        _listStores = listStores;
        _onClickItemStore = onClickItemStore;
    }

    @NonNull
    @Override
    public ItemStoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_store , parent , false);
        return new RecyclerViewItemStores.ItemStoreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemStoreViewHolder holder, int position) {
        UserStoreModel storeModel = _listStores.get(position);
        holder._titleStore.setText(storeModel.getStoreName());
        holder._addressStore.setText(storeModel.getStoreAddress());
        holder._phoneStore.setText(storeModel.getStorePhone());

        holder._btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemStore.onClickEditIcon(storeModel.getStoreId());
            }
        });

        holder._btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemStore.onClickDeleteIcon(storeModel.getStoreId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return _listStores.size();
    }

    public class ItemStoreViewHolder extends RecyclerView.ViewHolder{
        TextView _titleStore , _addressStore , _phoneStore;
        CardView _btnEdit , _btnDelete;
        public ItemStoreViewHolder(@NonNull View itemView) {
            super(itemView);
            _titleStore = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemStore_titleStore);
            _addressStore = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemStore_addressStore);
            _phoneStore = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemStore_phoneStore);
            _btnEdit = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemStore_btnEdit);
            _btnDelete = (CardView) itemView.findViewById(R.id.imageView_recyclerViewItemStore_btnDelete);
        }
    }

    public interface OnClickItemStore {
        void onClickEditIcon(long storeId);
        void onClickDeleteIcon(long storeId);
    }

}
