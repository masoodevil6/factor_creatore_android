package com.gogCompany.factorsaz.RecyclerViews.ViewHolders.ViewHoldersWithCrazyLoading;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

public class ItemFormViewHolder extends RecyclerView.ViewHolder{

    public CardView _cardForm;
    public Button _gotoNewFactor;
    public ImageView _imgSubscribe;
    public View _btnZoomImage;

    public ItemFormViewHolder(@NonNull View itemView) {
        super(itemView);

        _cardForm = (CardView) itemView.findViewById(R.id.cardView_recyclerViewItemForm_cardForm);
        _gotoNewFactor = (Button) itemView.findViewById(R.id.button_recyclerViewItemForm_gotoNewFactor);
        _imgSubscribe = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemForm_imgSubscribe);
        _btnZoomImage = (View) itemView.findViewById(R.id.layout_recyclerViewItemForm_btnZoomImage);
    }
}
