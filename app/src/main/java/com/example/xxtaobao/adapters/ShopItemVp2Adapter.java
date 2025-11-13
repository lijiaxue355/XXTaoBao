package com.example.xxtaobao.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.bumptech.glide.Glide;
import com.example.xxtaobao.R;

import java.util.List;

public class ShopItemVp2Adapter extends RecyclerView.Adapter<ShopItemVp2Adapter.shopItemVp2ViewHolder> {
    List<Integer> list;
    Context context;

    public ShopItemVp2Adapter(List<Integer> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public shopItemVp2ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        return new shopItemVp2ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_vp2_shopitemlist,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull shopItemVp2ViewHolder holder, int position) {
        Glide.with(context).load(list.get(position)).into(holder.imageView);
        Log.d("liiiii",list.get(position)+"");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class   shopItemVp2ViewHolder extends RecyclerView.ViewHolder{
        ImageView imageView;
        public shopItemVp2ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv_item_vp2_shopitemlist);
        }
    }

}
