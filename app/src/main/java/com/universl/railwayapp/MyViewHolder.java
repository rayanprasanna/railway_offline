package com.universl.railwayapp;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.universl.railwayapp.R;

public class MyViewHolder extends RecyclerView.ViewHolder {

    TextView name, from, to, arrive, leave, day, id, daily, classes;

    public MyViewHolder(@NonNull @org.jetbrains.annotations.NotNull View itemView){
        super(itemView);
        name = itemView.findViewById(R.id.stationTextView);
        from = itemView.findViewById(R.id.status3_1TextView);
        to = itemView.findViewById(R.id.status4_1TextView);
        arrive = itemView.findViewById(R.id.Time1_1TextView);
        leave = itemView.findViewById(R.id.Time2_1TextView);
        day = itemView.findViewById(R.id.day1_1TextView);
        id = itemView.findViewById(R.id.idview);
        daily = itemView.findViewById(R.id.dayview);
        classes = itemView.findViewById(R.id.classview);

    }

}
