package com.gogCompany.factorsaz.RecyclerViews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;
import com.squareup.picasso.Picasso;

import java.util.List;

import Retrofit.Models.Rules.RuleModel;
import Room.Models.FactorProductModel;

public class RecyclerViewItemRule extends RecyclerView.Adapter<RecyclerViewItemRule.ItemRuleViewHolder> {

    private Context _context;
    private List<RuleModel> _listRules;

    public RecyclerViewItemRule(Context context ,List<RuleModel> listRules){
        _context = context;
        _listRules = listRules;
    }

    @NonNull
    @Override
    public ItemRuleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_rule , parent , false);
        return new ItemRuleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemRuleViewHolder holder, int position) {
        RuleModel ruleModel = _listRules.get(position);

        String ruleImage = ruleModel.getUlrImage();
        Picasso.with(_context).load(ruleImage).error(R.drawable.icon_shield_gray).into(holder._imageRule);
        holder._titleRule.setText(ruleModel.getTitle());
        holder._descriptionRule.setText(ruleModel.getDescription());
    }

    @Override
    public int getItemCount() {
        return _listRules.size();
    }


    public class ItemRuleViewHolder extends RecyclerView.ViewHolder{

        ImageView _imageRule;
        TextView _titleRule;
        TextView _descriptionRule;

        public ItemRuleViewHolder(@NonNull View itemView) {
            super(itemView);

            _imageRule = (ImageView) itemView.findViewById(R.id.imageView_recyclerViewItemRule_imageRule);
            _titleRule = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemRule_titleRule);
            _descriptionRule = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemRule_descriptionRule);
        }
    }

}
