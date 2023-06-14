package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import java.util.ArrayList;
import java.util.List;

import Retrofit.Models.CategoryAndForm.FormCategoryModel;

public class RecyclerViewItemFormCategory extends RecyclerView.Adapter<RecyclerViewItemFormCategory.ItemFormCategoryViewHolder> {

    List<ItemFormCategoryViewModel> _listFormCategoryViewModel = new ArrayList<>();

    Context _context;
    long _categorySelectedDefault;
    List<FormCategoryModel> _formCategories;
    OnClickItemFormCategory _onClickItemFormCategory;
    public RecyclerViewItemFormCategory(Context context , long categorySelectedDefault , List<FormCategoryModel> formCategories , OnClickItemFormCategory onClickItemFormCategory){
        this._context = context;
        this._categorySelectedDefault = categorySelectedDefault;
        this._formCategories = formCategories;
        this._onClickItemFormCategory = onClickItemFormCategory;
    }


    @NonNull
    @Override
    public ItemFormCategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_form_category , parent , false);
        return new ItemFormCategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemFormCategoryViewHolder holder, int position) {
        FormCategoryModel itemFormCategories = _formCategories.get(position);

        addToListFormCategory(holder , itemFormCategories.getId());
        setItemsFormCategoryToTargetBg(_categorySelectedDefault);

        holder._titleFormCategory.setText(itemFormCategories.getTitle());
        holder._cardFormCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemFormCategory.onSelectFormCategory(itemFormCategories.getId());
                _categorySelectedDefault = itemFormCategories.getId();
                setItemsFormCategoryToTargetBg(itemFormCategories.getId());
            }
        });
    }



    private void addToListFormCategory(ItemFormCategoryViewHolder holder, long id) {
        /*boolean existInList = false;
        for (ItemFormCategoryViewModel ItemFormCategoryViewModel: _listFormCategoryViewModel) {
            if (ItemFormCategoryViewModel.getFormCategoryId() == id){
                existInList = true;
                break;
            }
        }
        if (!existInList){

        }*/

        ItemFormCategoryViewModel itemFormCategoryViewHolder = new ItemFormCategoryViewModel();
        itemFormCategoryViewHolder.setFormCategoryId(id);
        itemFormCategoryViewHolder.setFormCategoryView(holder);
        _listFormCategoryViewModel.add(itemFormCategoryViewHolder);
    }

    private void setItemsFormCategoryToTargetBg(long formCategoryIdSelected) {
        int colorDefault = _context.getResources().getColor(R.color.grey_100);
        int colorSelected = _context.getResources().getColor(R.color.lightBlue_500);

        int textColorWhite = _context.getResources().getColor(R.color.white);
        int textColorBlack = _context.getResources().getColor(R.color.black);
        for (ItemFormCategoryViewModel ItemFormCategoryViewModel: _listFormCategoryViewModel) {
            if (ItemFormCategoryViewModel.getFormCategoryId() == formCategoryIdSelected){
                ItemFormCategoryViewModel.getFormCategoryView()._cardFormCategory.setCardBackgroundColor(colorSelected);
                ItemFormCategoryViewModel.getFormCategoryView()._titleFormCategory.setTextColor(textColorWhite);
            }
            else {
                ItemFormCategoryViewModel.getFormCategoryView()._cardFormCategory.setCardBackgroundColor(colorDefault);
                ItemFormCategoryViewModel.getFormCategoryView()._titleFormCategory.setTextColor(textColorBlack);
            }

        }
    }

    @Override
    public int getItemCount() {
        return _formCategories.size();
    }


    public class ItemFormCategoryViewHolder extends RecyclerView.ViewHolder{
        CardView _cardFormCategory;
        TextView _titleFormCategory;

        public ItemFormCategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            _cardFormCategory = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemFormCategory_cardFormCategory);
            _titleFormCategory = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemFormCategory_titleFormCategory);
        }
    }

    public interface OnClickItemFormCategory{
        void onSelectFormCategory(long formCategoryId);
    }



    class ItemFormCategoryViewModel{
        private long formCategoryId;
        private RecyclerViewItemFormCategory.ItemFormCategoryViewHolder formCategoryView;

        public long getFormCategoryId() {
            return formCategoryId;
        }

        public void setFormCategoryId(long formCategoryId) {
            this.formCategoryId = formCategoryId;
        }

        public RecyclerViewItemFormCategory.ItemFormCategoryViewHolder getFormCategoryView() {
            return formCategoryView;
        }

        public void setFormCategoryView(RecyclerViewItemFormCategory.ItemFormCategoryViewHolder formCategoryView) {
            this.formCategoryView = formCategoryView;
        }
    }
}



