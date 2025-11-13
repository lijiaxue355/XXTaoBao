package com.example.xxtaobao.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.xxtaobao.R;

import java.util.List;

public class VideoRecyAdapter extends RecyclerView.Adapter<VideoRecyAdapter.VideoViewHolder> {
    List<String> list;
    public  viewnotattach viewnotattach;
    public interface viewnotattach{
        void firstIsOk(int position);
    }
    public void getiffirstok(viewnotattach viewnotattach){
        this.viewnotattach = viewnotattach;
    }
    public VideoRecyAdapter(List<String> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recy_videoplay_shiping,parent,false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        if(position==2){
            holder.imageView.setImageResource(R.drawable.mytaobaotitle);
            holder.name.setText("xuanxuanxx");
            holder.wenan.setText("张显宗 我牙疼");
        }else if(position == 1){
            holder.imageView.setImageResource(R.drawable.android);
            holder.name.setText("Wen");
            holder.wenan.setText("刀马刀马");
        }
        else if(position == 0){
            holder.itemView.post(new Runnable() {
                @Override
                public void run() {
                    viewnotattach.firstIsOk(holder.getBindingAdapterPosition());
                }
            });
        }else{
            holder.imageView.setImageResource(R.drawable.title1);
            holder.name.setText("killua");
            holder.wenan.setText("你和雪有一个共同点 落在眉睫 都是泪水");
        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class VideoViewHolder extends RecyclerView.ViewHolder{
        public PlayerView playerView;
        ImageView imageView;
        TextView name;
        TextView wenan;
       public   View views;
        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            playerView = itemView.findViewById(R.id.pv_shiping);
            name = itemView.findViewById(R.id.tv_name_shiping);
            wenan = itemView.findViewById(R.id.tv_wenan_shiping);
            imageView = itemView.findViewById(R.id.iv_title_shiping);
            views = itemView.findViewById(R.id.cons_bottom_shiping);
        }
    }
}
