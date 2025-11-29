package com.example.customlistview;

import android.app.Activity;
import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public class CustomListViewAdapter extends RecyclerView.Adapter<CustomListViewAdapter.ViewHolder> {
    private Activity context;
    private Integer[] images;
    private String[] names;
    private String[] infos;

    public CustomListViewAdapter(String[] names, String[] infos,Integer[] images) {
        this.names = names;
        this.infos = infos;
        this.images = images;
    }


    public static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView imageView;
        TextView tvName,tvInfo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.image);
            tvName = itemView.findViewById(R.id.name);
            tvInfo = itemView.findViewById(R.id.description);
        }



    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view=LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.tvName.setText(names[position]);
        holder.tvInfo.setText(infos[position]);
        holder.imageView.setImageResource(images[position]);

    }
    @Override
    public int getItemCount() {
        return names.length;
    }
}



