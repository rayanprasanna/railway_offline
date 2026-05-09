package com.universl.railwayapp;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.universl.railwayapp.R;

public class MyViewHolder1 extends RecyclerView.ViewHolder{

    TextView name, arrive, leave;

    public MyViewHolder1(@NonNull @org.jetbrains.annotations.NotNull View itemView) {
        super(itemView);
        name = itemView.findViewById(R.id.stationTextView1);
        arrive = itemView.findViewById(R.id.Time3_1TextView);
        leave = itemView.findViewById(R.id.Time4_1TextView);
    }
}
