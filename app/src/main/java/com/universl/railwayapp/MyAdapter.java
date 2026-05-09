package com.universl.railwayapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.universl.railwayapp.R;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyViewHolder> {
    Context context;
    List<Station> items;
    SelectListner listner;

    public MyAdapter(Context context, List<Station> items, SelectListner listner) {
        this.context = context;
        this.items = items;
        this.listner = listner;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(context).inflate(R.layout.separate_card,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.name.setText(items.get(position).getStation_name());
        holder.from.setText(items.get(position).getFrom());
        holder.to.setText(items.get(position).getTo());
        holder.arrive.setText(items.get(position).getArrive());
        holder.leave.setText(items.get(position).getLeave());
        holder.day.setText(items.get(position).getDay());
        holder.id.setText(items.get(position).getNum());
        holder.daily.setText(items.get(position).getDaily());
        holder.classes.setText(items.get(position).getClasses());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listner.onItemClicked(items.get(position));
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
