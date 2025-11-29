package com.example.hazi_5;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class CurrencyAdapter extends BaseAdapter {
    private int currentPosition=-1;
    private Activity context;
    private final List<Currency> currencies;

    public CurrencyAdapter(Activity context, List<Currency> currencies) {
        this.context = context;
        this.currencies = currencies;
    }

    @Override public int getCount() { return currencies.size(); }
    @Override public Object getItem(int position) { return currencies.get(position); }
    @Override public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_currency, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }




        Currency c = currencies.get(position);
        holder.tvFullName.setText(c.fullName);
        holder.tvShortName.setText(c.shortName);
        holder.tvBuyRate.setText(c.buyRate);
        holder.tvSellRate.setText(c.sellRate);

        holder.tvFullName.setTextColor(c.textColor);


        if(c.isExpanded){
            holder.tvBuyRate.setVisibility(View.VISIBLE);
            holder.tvSellRate.setVisibility(View.VISIBLE);
        }
        else{
            holder.tvBuyRate.setVisibility(View.GONE);
            holder.tvSellRate.setVisibility(View.GONE);
        }

        convertView.setOnClickListener(v->{
            c.isExpanded=!c.isExpanded;
            notifyDataSetChanged();
        });


        convertView.setOnLongClickListener(v->{
            currentPosition = position;
        return false;

        });

        return convertView;
    }

    static class ViewHolder {
        ImageView ivFlag;
        TextView tvFullName, tvShortName;
        TextView tvBuyRate, tvSellRate;

        ViewHolder(View v) {
            tvFullName = v.findViewById(R.id.tvFullName);
            tvShortName = v.findViewById(R.id.tvShortName);
            tvBuyRate = v.findViewById(R.id.tvBuyRate);
            tvSellRate = v.findViewById(R.id.tvSellRate);
        }
    }
}
