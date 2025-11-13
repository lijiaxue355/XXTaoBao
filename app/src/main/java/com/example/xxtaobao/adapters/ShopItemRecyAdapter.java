package com.example.xxtaobao.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.xxtaobao.R;
import com.example.xxtaobao.Utils;
import com.example.xxtaobao.classadapter.SmallVp2BigShopRecyClass;

import java.util.List;

public class ShopItemRecyAdapter extends RecyclerView.Adapter<ShopItemRecyAdapter.ShopitemViewHolder> {
List<Integer> list;
Context context;
public ShopItemRecyAdapter(List<Integer> list,Context context)
{
    this.list = list;
    this.context  = context;
}

@NonNull
@Override
public  ShopItemRecyAdapter.ShopitemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recy_shopitem_photo,parent,false);
    ShopItemRecyAdapter.ShopitemViewHolder viewHolders = new ShopItemRecyAdapter.ShopitemViewHolder(view);
    return viewHolders;
}

@Override
public void onBindViewHolder(@NonNull ShopItemRecyAdapter.ShopitemViewHolder holder, int position) {
   int  recyClass = list.get(position);
    Glide.with(context).load(recyClass).into(holder.image_title);
}




@Override
public int getItemCount() {
    return list.size();
}

static class ShopitemViewHolder extends RecyclerView.ViewHolder{
    ImageView image_title;


    public ShopitemViewHolder(@NonNull View itemView) {
        super(itemView);
        image_title = itemView.findViewById(R.id.iv_shopitem);

    }
}


}
