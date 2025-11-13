package com.example.xxtaobao.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.xxtaobao.R;
import com.example.xxtaobao.classadapter.MesHorRecyClass;

import java.util.List;

public class MesHorRecyAdapter extends RecyclerView.Adapter<MesHorRecyAdapter.mhviewholder>{
    List<MesHorRecyClass> list;

    public MesHorRecyAdapter(List<MesHorRecyClass> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public mhviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recy_meshor,parent,false);
        mhviewholder mhviewholder =  new mhviewholder(view);
        return mhviewholder;
    }

    @Override
    public void onBindViewHolder(@NonNull mhviewholder holder, int position) {
        MesHorRecyClass horRecyClass = list.get(position);
        holder.textView.setText(horRecyClass.getName());
        holder.imageView.setImageResource(horRecyClass.getImg());
        holder.textView.setTextColor(Color.parseColor(horRecyClass.getColor()));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class mhviewholder extends RecyclerView.ViewHolder{
        TextView textView;
        ImageView imageView;
        public mhviewholder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv_img_mesfg);
            textView = itemView.findViewById(R.id.tv_name_mesfg);
        }
    }
}
