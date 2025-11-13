package com.example.xxtaobao.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;

import com.example.xxtaobao.R;
import com.example.xxtaobao.classadapter.MesHorRecyClass;
import com.example.xxtaobao.classadapter.MesVerRecyClass;

import java.util.List;

public class MesVerRecyAdapter extends RecyclerView.Adapter<MesVerRecyAdapter.mvviewholder> {
    List<MesVerRecyClass> list;

    public MesVerRecyAdapter(List<MesVerRecyClass> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public MesVerRecyAdapter.mvviewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recy_mesver, parent, false);
        MesVerRecyAdapter.mvviewholder mhviewholder = new MesVerRecyAdapter.mvviewholder(view);
        return mhviewholder;
    }

    @Override
    public void onBindViewHolder(@NonNull MesVerRecyAdapter.mvviewholder holder, int position) {
        MesVerRecyClass horRecyClass = list.get(position);
       if(holder!=null){
           if(position== list.size() -1){
               LayoutParams layoutParams = (LayoutParams)holder.con.getLayoutParams();
               layoutParams.bottomMargin = 125;
               holder.con.setLayoutParams(layoutParams);
           }
           if(horRecyClass.getCount()==0){
               holder.count.setVisibility(View.GONE);
               holder.view.setVisibility(View.GONE);
           }else{
               holder.count.setText(String.valueOf(horRecyClass.getCount()));
           }

         holder.imageView.setImageResource(horRecyClass.getImg());
         holder.mes.setText(horRecyClass.getMes());
         holder.name.setText(horRecyClass.getName());
         holder.time.setText(horRecyClass.getTime());
       }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class mvviewholder extends RecyclerView.ViewHolder {
        TextView name;
        TextView mes;
        TextView time;
        TextView count;
        ImageView imageView;
        View view;
        View con;

        public mvviewholder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv_title_mesver);
             mes = itemView.findViewById(R.id.tv_messs_mesfgs);
            name = itemView.findViewById(R.id.tv_name_mesfgs);
            time = itemView.findViewById(R.id.tv_time_mesfg);
            count = itemView.findViewById(R.id.tv_mescount_mesfgs);
            view = itemView.findViewById(R.id.cv_mescount_mesfgs);
            con = itemView.findViewById(R.id.con_item_rrecy_mesver);
        }
    }
}