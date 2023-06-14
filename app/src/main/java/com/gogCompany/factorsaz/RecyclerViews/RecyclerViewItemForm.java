package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.squareup.picasso.Picasso;

import java.util.List;

import Retrofit.Models.CategoryAndForm.Forms.FormModel;

public class RecyclerViewItemForm extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int VIEW_TYPE_ITEM_FORM = 0;
    private final int VIEW_TYPE_PROGRESS = 1;

    Context _context;
    List<FormModel> _listForm;
    OnClickItemForm _onClickItemForm;
    public RecyclerViewItemForm(Context context , List<FormModel> listForm , OnClickItemForm onClickItemForm){
        _context = context;
        _listForm = listForm;
        _onClickItemForm = onClickItemForm;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_ITEM_FORM) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_form , parent ,false);
            return  new ItemFormViewHolder(view);
        } else if (viewType == VIEW_TYPE_PROGRESS) {
            View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_progress_get_more_data , parent ,false);
            return new ItemProgressViewHolder(view);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemFormViewHolder) {
            prepareHolderItemForm((ItemFormViewHolder) holder, position);
        }
        else {
            prepareHolderLoadingMoreData((RecyclerViewItemSubscribe.ItemProgressViewHolder) holder);
        }
    }

    @Override
    public int getItemCount() {
        if (_listForm == null){
            return 0;
        }
        else {
            return _listForm.size();
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (_listForm.get(position) == null){
            return VIEW_TYPE_PROGRESS;
        }
        else {
            return VIEW_TYPE_ITEM_FORM;
        }
    }


    private void prepareHolderLoadingMoreData(RecyclerViewItemSubscribe.ItemProgressViewHolder holder) {

    }

    private void prepareHolderItemForm(ItemFormViewHolder holder, int position) {
        FormModel itemForm = _listForm.get(position);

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


    public class ItemFormViewHolder extends RecyclerView.ViewHolder{

        CardView _cardForm;
        Button _gotoNewFactor;
        ImageView _imgSubscribe;
        View _btnZoomImage;

        public ItemFormViewHolder(@NonNull View itemView) {
            super(itemView);

            _cardForm = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemForm_cardForm);
            _gotoNewFactor = (Button) itemView.findViewById(R.id.button_recyclerViewItemForm_gotoNewFactor);
            _imgSubscribe = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemForm_imgSubscribe);
            _btnZoomImage = (View) itemView.findViewById(R.id.layout_recyclerViewItemForm_btnZoomImage);
        }
    }


    public class ItemProgressViewHolder extends RecyclerView.ViewHolder{
        public ItemProgressViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }


    public interface OnClickItemForm {
        void onClickNewFactor(long formId);
        void onClickZoomForm(String formImageSrc);
    }

}
