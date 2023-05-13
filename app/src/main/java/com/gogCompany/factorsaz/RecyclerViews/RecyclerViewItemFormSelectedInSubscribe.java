package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.media.Image;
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

public class RecyclerViewItemFormSelectedInSubscribe extends RecyclerView.Adapter<RecyclerViewItemFormSelectedInSubscribe.ItemFormSelectedViewHolder> {


    Context _context;
    List<FormModel> _listForm;
    OnClickItemForm _onClickItemForm;
    public RecyclerViewItemFormSelectedInSubscribe(Context context ,  List<FormModel> listForm , OnClickItemForm onClickItemForm){
        this._context = context;
        this._listForm = listForm;
        this._onClickItemForm = onClickItemForm;
    }


    @NonNull
    @Override
    public ItemFormSelectedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_form_selected_in_subscribe , parent , false);
        return new ItemFormSelectedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemFormSelectedViewHolder holder, int position) {
        FormModel itemForm = _listForm.get(position);

        holder._titleForm.setText(itemForm.getName());
        Picasso.with(_context).load(itemForm.getImages().getCurrentImageSource()).into(holder._imgForm);
        holder._btnZoomImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                _onClickItemForm.onClickZoomForm(itemForm.getImages().getCurrentImageSource());
            }
        });

    }

    @Override
    public int getItemCount() {
        return _listForm.size();
    }

    public class ItemFormSelectedViewHolder extends RecyclerView.ViewHolder{

        TextView _titleForm;
        ImageView _imgForm;
        View _btnZoomImage;

        public ItemFormSelectedViewHolder(@NonNull View itemView) {
            super(itemView);

            _titleForm = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemFormSelectedInSubscribe_titleForm);
            _imgForm = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemFormSelectedInSubscribe_imgForm);
            _btnZoomImage = (View) itemView.findViewById(R.id.layout_recyclerViewItemFormSelectedInSubscribe_btnZoomImage);

        }
    }

    public interface OnClickItemForm {
        void onClickZoomForm(String formImageSrc);
    }
}
