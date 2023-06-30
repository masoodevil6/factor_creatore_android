package com.gogCompany.factorsaz.RecyclerViews.Recyclers.Sample;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.gogCompany.factorsaz.R;

import org.eazegraph.lib.charts.PieChart;
import org.eazegraph.lib.models.PieModel;

import java.util.List;

import Retrofit.Models.Subscribes.SubscribesModel;

public class RecyclerViewItemSubscribeActive extends RecyclerView.Adapter<RecyclerViewItemSubscribeActive.ItemSubscribeActiveViewHolder> {

    Context _context;
    List<SubscribesModel> _listSubscribe;
    public RecyclerViewItemSubscribeActive(Context context , List<SubscribesModel> listSubscribe){
        _context = context;
        _listSubscribe = listSubscribe;
    }


    @NonNull
    @Override
    public ItemSubscribeActiveViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(_context).inflate(R.layout.recycler_view_item_subscribe_active , parent , false);
        return new ItemSubscribeActiveViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemSubscribeActiveViewHolder holder, int position) {
        SubscribesModel subscribeModel = _listSubscribe.get(position);

        double timeActive = subscribeModel.getPercentActive();
        double timeTotal = 100 - timeActive;

        holder._titleActive.setText(subscribeModel.getTitle());
        holder._textActive.setText(subscribeModel.getNowToEndText());
        holder._textTotal.setText(subscribeModel.getStartToEndText());

        holder._circleChart.addPieSlice(
                new PieModel(
                        subscribeModel.getNowToEndText(),
                        (float) timeActive,
                        Color.parseColor("#28a745")));

        holder._circleChart.addPieSlice(
                new PieModel(
                        subscribeModel.getStartToEndText(),
                        (float) timeTotal,
                        Color.parseColor("#dc3545")));
    }

    @Override
    public int getItemCount() {
        return _listSubscribe.size();
    }

    public class ItemSubscribeActiveViewHolder extends RecyclerView.ViewHolder{
        TextView _titleActive , _textActive , _textTotal;
        PieChart _circleChart;
        public ItemSubscribeActiveViewHolder(@NonNull View itemView) {
            super(itemView);

            _titleActive = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSubscribeActive_titleActive);
            _circleChart = (PieChart) itemView.findViewById(R.id.pieChart_recyclerViewItemSubscribeActive_circleChart);
            _textActive = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSubscribeActive_textActive);
            _textTotal = (TextView) itemView.findViewById(R.id.textView_recyclerViewItemSubscribeActive_textTotal);
        }
    }
}
