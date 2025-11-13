package com.example.xxtaobao.adapters;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.xxtaobao.R;
import com.example.xxtaobao.classadapter.SmallVp2BigRecyClass;

import java.util.List;

public class SmallVp2BigRecyAdapter extends RecyclerView.Adapter<SmallVp2BigRecyAdapter.ViewHolders> {
    List<SmallVp2BigRecyClass> list;
   StaggeredGridLayoutManager.LayoutParams layoutParams;
   private onItemLisener onItemLisener;
   public interface onItemLisener{
       void onItemClickLisener(String shopname);
       void onItemLongClickLisener();
   }

    public void setOnItemLisener(onItemLisener onItemLisener) {
        this.onItemLisener = onItemLisener;
    }

    public SmallVp2BigRecyAdapter(List<SmallVp2BigRecyClass> list, StaggeredGridLayoutManager.LayoutParams params) {
        this.list = list;
        layoutParams = params;
    }

    @NonNull
    @Override
    public ViewHolders onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recy_homebigvp2,parent,false);
        ViewHolders viewHolders = new ViewHolders(view);
        StaggeredGridLayoutManager.LayoutParams staggeredGridLayoutManager = new StaggeredGridLayoutManager.LayoutParams(StaggeredGridLayoutManager.LayoutParams.MATCH_PARENT,
                StaggeredGridLayoutManager.LayoutParams.WRAP_CONTENT);
        view.setLayoutParams(staggeredGridLayoutManager);
        return viewHolders;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolders holder, @SuppressLint("RecyclerView") int position) {
        SmallVp2BigRecyClass recyClass = list.get(position);
        holder.view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               if(onItemLisener!=null){
                   onItemLisener.onItemClickLisener(list.get(holder.getBindingAdapterPosition()).getMaintext());
                   onItemLisener.onItemLongClickLisener();
               }
            }
        });
//        ConstraintLayout recyclerView = (ConstraintLayout) holder.view.getParent();
//        StaggeredGridLayoutManager.LayoutParams layoutManager =(StaggeredGridLayoutManager.LayoutParams) recyclerView.getLayoutParams();
//        ConstraintLayout.LayoutParams layoutParam=(ConstraintLayout.LayoutParams) holder.view.getLayoutParams();
//        int spanIndex = layoutManager.getSpanIndex();
//        Log.d("wxhmself",spanIndex+""+position);
//        if(spanIndex == 0){
//             Log.d("wxhmself",spanIndex+""+position);
//            layoutParam.leftMargin = 23;
//            layoutParam.rightMargin = 5;
//
//            holder.view.setLayoutParams(layoutParam);
//         }else if(spanIndex == 1){
//            layoutParam.leftMargin = 5;
//            layoutParam.rightMargin = 23;
//
//            holder.view.setLayoutParams(layoutParam);
//         }
        if(holder!=null){
            Log.d("ljxxhself",position+"");
            if(recyClass.isIsdazhe()){
                holder.quan.setText("券后价");
            }
            else{
                holder.quan.setVisibility(View.GONE);
            }
            holder.count.setText(recyClass.getCount());
            holder.money.setText(recyClass.getMoney());
            if(recyClass.isIsdescription()){
                holder.tv_description.setText(recyClass.getDescription());
            }
            else{
                holder.tv_description.setVisibility(View.GONE);
                holder.iv_hot.setVisibility(View.GONE);
            }
            if(recyClass.isIsskycat()){
                holder.iv_skycat.setImageResource(R.drawable.skycat);
            }else{
                holder.iv_skycat.setVisibility(View.GONE);
            }
            holder.tv_title.setText(recyClass.getMaintext());
            holder.image_title.setImageResource(recyClass.getImage_title());
        }
    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolders extends RecyclerView.ViewHolder {
        ImageView image_title;
        TextView tv_title;
        TextView tv_description;
        ImageView iv_skycat;
        ImageView iv_hot;
        TextView money;
        TextView count;
        TextView quan;
         View view;



        public ViewHolders(@NonNull View itemView) {
            super(itemView);
            image_title = itemView.findViewById(R.id.iv_shop_homebigvp2);
            tv_title = itemView.findViewById(R.id.tv_title_homebigvp2);
            tv_description = itemView.findViewById(R.id.tv_description_homebigvp2);
            iv_skycat = itemView.findViewById(R.id.iv_cat_homebigvp2);
            iv_hot = itemView.findViewById(R.id.iv_hot_homebigvp2);
            money = itemView.findViewById(R.id.tv_money_homebigvp2);
            count = itemView.findViewById(R.id.tv_count_homebigvp2);
            quan = itemView.findViewById(R.id.tv_dazhe_homebigvp2);
            view = itemView.findViewById(R.id.cv_name_homebigvp2);
        }

    }

}
