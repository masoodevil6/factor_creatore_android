package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.ArrayList;
import java.util.List;

import Retrofit.Models.CategoryAndForm.FormCategoryModel;
import Room.Models.ProductUnitModel;
import Room.Models.UserStoreModel;

public class RecyclerViewItemSelectStore extends RecyclerView.Adapter<RecyclerViewItemSelectStore.ItemSelectStoreViewHolder>{


    List<ItemSelectStore> _listStoresItems = new ArrayList<>();
    String _textSelectedEmpty;



    Context _context;
    UserStoreModel _storeDefaultModel;
    List<UserStoreModel> _totalListStores = new ArrayList<>();
    OnClickItemSelectStore _onClickItemSelectStore;
    public RecyclerViewItemSelectStore(Context context , UserStoreModel storeDefaultModel , List<UserStoreModel> _listStores ,OnClickItemSelectStore onClickItemSelectStore){
        this._context = context;
        this._storeDefaultModel = storeDefaultModel;
        this._onClickItemSelectStore = onClickItemSelectStore;
        _textSelectedEmpty = _context.getString(R.string.textView_recyclerViewItemSelectStore_titleDeleteStore);

        UserStoreModel userStoreModel = new UserStoreModel();
        userStoreModel.setStoreName(_textSelectedEmpty);
        _totalListStores.add(userStoreModel);
        _totalListStores.addAll(_listStores);
    }



    @NonNull
    @Override
    public ItemSelectStoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_select_store , parent , false);
        return new ItemSelectStoreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemSelectStoreViewHolder holder, int position) {
        UserStoreModel userStoreModel = _totalListStores.get(position);

        addToListItemSelectStore(holder , userStoreModel.getStoreId());
        setItemsSelectStoreToTargetBg(_storeDefaultModel.getStoreId());
        holder._titleStore.setText(userStoreModel.getStoreName());

        holder._cardStore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (userStoreModel.getStoreId() == 0){
                    _onClickItemSelectStore.onSelectFormCategory(new UserStoreModel());
                }
                else {
                    _onClickItemSelectStore.onSelectFormCategory(userStoreModel);
                }
                _storeDefaultModel = userStoreModel;
                setItemsSelectStoreToTargetBg(userStoreModel.getStoreId());
            }
        });


        holder._moreStore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(_context , v);
                MenuInflater inflater = popupMenu.getMenuInflater();
                if ( userStoreModel.getStoreId() == 0){
                    inflater.inflate(R.menu.menu_more_select_recycler_view , popupMenu.getMenu());
                }
                else {
                    inflater.inflate(R.menu.menu_more_select_and_delete_recycler_view , popupMenu.getMenu());
                }
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int itemId = item.getItemId();
                        switch (itemId){
                            case R.id.menu_selectRecyclerView_btnSelect:

                                if (userStoreModel.getStoreId() == 0){
                                    _onClickItemSelectStore.onSelectFormCategory(new UserStoreModel());
                                }
                                else {
                                    _onClickItemSelectStore.onSelectFormCategory(userStoreModel);
                                }
                                _storeDefaultModel = userStoreModel;
                                setItemsSelectStoreToTargetBg(userStoreModel.getStoreId());

                                break;
                            case R.id.menu_selectRecyclerView_btnEdite:
                                _onClickItemSelectStore.onEditStore(userStoreModel.getStoreId());
                                break;

                            case R.id.menu_selectRecyclerView_btnDelete:
                                _onClickItemSelectStore.onDeleteStore(userStoreModel.getStoreId() , _storeDefaultModel.getStoreId());
                                break;
                        }

                        return false;
                    }
                });

                popupMenu.show();
            }
        });
    }



    @Override
    public int getItemCount() {
        return _totalListStores.size();
    }

    private void addToListItemSelectStore(ItemSelectStoreViewHolder holder, long userStoreId) {
        ItemSelectStore itemSelectStore = new ItemSelectStore();
        itemSelectStore.setStoreId(userStoreId);
        itemSelectStore.setStoreViewHolder(holder);
        _listStoresItems.add(itemSelectStore);
    }

    private void setItemsSelectStoreToTargetBg(long userStoreId) {
        int colorDefault = _context.getResources().getColor(R.color.grey_100);
        int colorSelected = _context.getResources().getColor(R.color.lightBlue_500);
        int colorEmpty = _context.getResources().getColor(R.color.red_danger);

        int textColorWhite = _context.getResources().getColor(R.color.white);
        int textColorBlack = _context.getResources().getColor(R.color.black);

        for(int i=0 ; i<_listStoresItems.size() ; i++){
            ItemSelectStore itemSelectStore = _listStoresItems.get(i);

            if (itemSelectStore.getStoreId() == userStoreId){
                itemSelectStore.getStoreViewHolder()._cardStore.setCardBackgroundColor(colorSelected);
                itemSelectStore.getStoreViewHolder()._titleStore.setTextColor(textColorWhite);
            }
            else {
                if (itemSelectStore.getStoreId() == 0){
                    itemSelectStore.getStoreViewHolder()._cardStore.setCardBackgroundColor(colorEmpty);
                    itemSelectStore.getStoreViewHolder()._titleStore.setTextColor(textColorWhite);
                }
                else {
                    itemSelectStore.getStoreViewHolder()._cardStore.setCardBackgroundColor(colorDefault);
                    itemSelectStore.getStoreViewHolder()._titleStore.setTextColor(textColorBlack);
                }
            }
        }
    }



    public class ItemSelectStoreViewHolder extends RecyclerView.ViewHolder{

        ImageView _moreStore;
        CardView _cardStore;
        TextView _titleStore;

        public ItemSelectStoreViewHolder(@NonNull View itemView) {
            super(itemView);
            _moreStore = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemSelectStore_moreStore);
            _cardStore = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemSelectStore_cardStore);
            _titleStore = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSelectStore_titleStore);
        }
    }


    public interface OnClickItemSelectStore{
        void onSelectFormCategory(UserStoreModel storeModel);
        void onEditStore(long storeId);
        void onDeleteStore(long storeId , long storeIdSelected);
    }



    class ItemSelectStore{
        private long StoreId;
        private ItemSelectStoreViewHolder StoreViewHolder;

        public long getStoreId() {
            return StoreId;
        }
        public void setStoreId(long storeId) {
            StoreId = storeId;
        }

        public ItemSelectStoreViewHolder getStoreViewHolder() {
            return StoreViewHolder;
        }
        public void setStoreViewHolder(ItemSelectStoreViewHolder storeViewHolder) {
            StoreViewHolder = storeViewHolder;
        }
    }

}
