package com.example.xxtaobao.adapters;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.example.xxtaobao.R;
import com.example.xxtaobao.classadapter.SmallVp2BigRecyClass;
import com.example.xxtaobao.classadapter.SmallVp2BigShopRecyClass;

import java.util.List;

public class SmallVp2BigShopRecyAdapter extends RecyclerView.Adapter<SmallVp2BigShopRecyAdapter.ShopViewHolder> {
    List<SmallVp2BigShopRecyClass> list;

    public SmallVp2BigShopRecyAdapter(List<SmallVp2BigShopRecyClass> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ShopViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recy_homebig11,parent,false);
        ShopViewHolder viewHolders = new ShopViewHolder(view);
        return viewHolders;
    }

    @Override
    public void onBindViewHolder(@NonNull ShopViewHolder holder, int position) {
        SmallVp2BigShopRecyClass recyClass = list.get(position);
        if(position == 0){
            ConstraintLayout.LayoutParams layoutParams=(ConstraintLayout.LayoutParams) holder.view.getLayoutParams();
            layoutParams.leftMargin = 0;
            holder.view.setLayoutParams(layoutParams);
        }
        if(holder!=null){

            holder.image_title.setImageResource(recyClass.getImg());
            holder.tv_description.setText(recyClass.getMes());
            holder.tv_title.setText(recyClass.getJiage());

        }
    }




    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ShopViewHolder extends RecyclerView.ViewHolder{
        ImageView image_title;
        TextView tv_title;
        TextView tv_description;
        View view;


        public ShopViewHolder(@NonNull View itemView) {
            super(itemView);
            image_title = itemView.findViewById(R.id.iv_img_homeshopbigrecy);
            tv_title = itemView.findViewById(R.id.tv_mes_homeshopbigrecy);
            tv_description = itemView.findViewById(R.id.tv_money_homebigvp2);
            view = itemView.findViewById(R.id.cv_homeshopbigrecy);

        }
    }

}

