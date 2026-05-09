package com.universl.railwayapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.universl.railwayapp.R;

import java.util.List;

public class MyAdapter1 extends RecyclerView.Adapter<MyViewHolder1>{
    Context context;
    List<Train> items1;

    public MyAdapter1(Context context, List<Train> items1) {
        this.context = context;
        this.items1 = items1;
    }

    @NonNull
    @Override
    public MyViewHolder1 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder1(LayoutInflater.from(context).inflate(R.layout.separate_card1,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder1 holder, int position) {
        holder.name.setText(items1.get(position).getStation_name());
        holder.arrive.setText(items1.get(position).getArrive());
        holder.leave.setText(items1.get(position).getLeave());
    }

    @Override
    public int getItemCount() {
        return items1.size();
    }
}
