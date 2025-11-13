package com.example.xxtaobao.shiping;

import android.media.browse.MediaBrowser;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

import com.example.xxtaobao.MainActivity;
import com.example.xxtaobao.R;
import com.example.xxtaobao.adapters.VideoRecyAdapter;
import com.example.xxtaobao.databinding.ShipingBinding;

import java.util.LinkedList;
import java.util.List;

public class ShiPingFragment extends Fragment {

    ShipingBinding binding;
    PagerSnapHelper pagerSnapHelper;
    LinearLayoutManager linearLayoutManager;
    VideoRecyAdapter videoRecyAdapter;
    int currentPositon = -1;
    PlayerView currentPlayerView;
    List<String> list;
    ExoPlayer exoPlayer;
    Handler handler = new Handler(Looper.getMainLooper());
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ShipingBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        binding = null;
        super.onDestroyView();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        list = new LinkedList<>();
        //准备好我们所需要的资源文件
        list.add("android.resource://"+((MainActivity)getActivity()).getPackageName()+"/"+ R.raw.firstviedo);
        list.add("android.resource://"+getActivity().getPackageName()+"/"+R.raw.sec1);
        list.add("android.resource://"+getActivity().getPackageName()+"/"+R.raw.thrid);
        list.add("android.resource://"+getActivity().getPackageName()+"/"+R.raw.fourth);
         videoRecyAdapter = new VideoRecyAdapter(list);
        linearLayoutManager = new LinearLayoutManager(getContext(),LinearLayoutManager.VERTICAL,false);
        binding.recyShiping.setAdapter(videoRecyAdapter);
        binding.recyShiping.setLayoutManager(linearLayoutManager);

        pagerSnapHelper = new PagerSnapHelper();
        pagerSnapHelper.attachToRecyclerView(binding.recyShiping);

        exoPlayer =new  ExoPlayer.Builder(getContext()).build();
        exoPlayer.setRepeatMode(ExoPlayer.REPEAT_MODE_ONE);


        binding.recyShiping.post(new Runnable() {
            @Override
            public void run() {
                binding.recyShiping.smoothScrollBy(0,2);
                videoRecyAdapter.getiffirstok(new VideoRecyAdapter.viewnotattach() {
                    @Override
                    public void firstIsOk(int position) {
                     if(currentPositon==-1){
                         playVideo(true);
                     }
                    }
                });
            }
        });
        binding.recyShiping.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                if(newState == RecyclerView.SCROLL_STATE_IDLE){
                    playVideo(false);
                }
                super.onScrollStateChanged(recyclerView, newState);
            }
        });

        exoPlayer.addListener(new Player.Listener() {
            @Override
            public void onIsPlayingChanged(boolean isPlaying) {
                ( (MainActivity)getActivity()).comebottomnagavitionview(isPlaying);
                View view1 = pagerSnapHelper.findSnapView(linearLayoutManager);
                int positions = binding.recyShiping.getChildAdapterPosition(view1);
                VideoRecyAdapter.VideoViewHolder viewHolder = (VideoRecyAdapter.VideoViewHolder) binding.recyShiping.findViewHolderForAdapterPosition(positions);
                View view2 = viewHolder.views;
                if(isPlaying){
                    //gaoyuan出现
                     view2.setVisibility(View.VISIBLE);
                }else{
                    //高远消失

                }
                Player.Listener.super.onIsPlayingChanged(isPlaying);
            }
        });

    }
    private void playVideo(boolean t) {
        //大概逻辑就是，，通过吸附类得到当前页的view->通过当前view得到当前位置->判断这个位置是不是没变化->清楚上一个视频的player
        //->更新当前页->重置player;
        //其实主要的点就是  判断这个页是不是之前的，清楚以及重置
        //那我们来写把嘻嘻；

        View currentview = pagerSnapHelper.findSnapView(linearLayoutManager);
        if(currentview == null) {
            return;
        }

            int position = binding.recyShiping.getChildAdapterPosition(currentview);
            if(position == RecyclerView.NO_POSITION) return;
            if(position == currentPositon){
                return;
            }

        if(currentPlayerView!=null){
            currentPlayerView.setPlayer(null);
        }
        //获得适配器当前页的viewHolder，，，所以我在购物车的Bug可以解决了，，，在clear List的时候，更新适配器中的view；
        VideoRecyAdapter.VideoViewHolder viewHolder = (VideoRecyAdapter.VideoViewHolder)
                binding.recyShiping.findViewHolderForAdapterPosition(position);
        PlayerView playerView = viewHolder.playerView;
        currentPlayerView = playerView;
        currentPositon = position;

        Uri uri = Uri.parse(list.get(position));
        MediaItem mediaItem = MediaItem.fromUri(uri);
        exoPlayer.setMediaItem(mediaItem);
        playerView.setPlayer(exoPlayer);
        exoPlayer.prepare();
        exoPlayer.play();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        if(hidden){

            exoPlayer.pause();
        }
        else{
            exoPlayer.setPlayWhenReady(true);
            exoPlayer.play();
        }
        super.onHiddenChanged(hidden);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        exoPlayer.release();
    }
}
