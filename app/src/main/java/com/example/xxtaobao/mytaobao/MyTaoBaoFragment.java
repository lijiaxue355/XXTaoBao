package com.example.xxtaobao.mytaobao;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.xxtaobao.MainActivity;
import com.example.xxtaobao.R;
import com.example.xxtaobao.adapters.BigVp2HeadAdapter;
import com.example.xxtaobao.adapters.SmallVp2HeadAdapter;
import com.example.xxtaobao.databinding.MytaobaoBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.LinkedList;
import java.util.List;

public class MyTaoBaoFragment extends Fragment {
    MytaobaoBinding binding;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = MytaobaoBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        binding = null;
        super.onDestroyView();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        binding.appbarlayoutMytaobao.addOnOffsetChangedListener(new AppBarLayout.BaseOnOffsetChangedListener() {
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                int height = binding.appbarlayoutMytaobao.getTotalScrollRange();
               float rate = (float) Math.abs(i)/height;
               if(rate>0.01f){

                   binding.top01GoneMytaobao.setVisibility(View.VISIBLE);
               }
              else {
                   binding.top01GoneMytaobao.setVisibility(View.GONE);
               }
               if(rate>=0.86514f){
                   Log.d("woaisunwenyu",rate+"");
                   binding.top02GoneMytaobao.setVisibility(View.VISIBLE);
               }
               else {
                   binding.top02GoneMytaobao.setVisibility(View.GONE);
               }
            }
        });

        List<Fragment> fragmentList = new LinkedList<>();
        GuessYouLikeFragment fragment = new GuessYouLikeFragment();
        GuessYouLikeFragment fragments = new GuessYouLikeFragment();
        GuessYouLikeFragment fragmentss = new GuessYouLikeFragment();
        fragmentList.add(fragment);
        fragmentList.add(fragments);
        fragmentList.add(fragmentss);
        BigVp2HeadAdapter bigVp2HeadAdapter = new BigVp2HeadAdapter(this,fragmentList);
         binding.vp2Mytaobao.setAdapter(bigVp2HeadAdapter);
        new TabLayoutMediator(binding.top022GoneMytaobao, binding.vp2Mytaobao, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                if(i == 0){
                    tab.setText("猜你喜欢");
                }
                else if(i == 1){
                    tab.setText("我的收藏");
                }
                else if(i == 2){
                    tab.setText("我的评价");
                }
            }
        }).attach();
        new TabLayoutMediator(binding.tlMytaobao, binding.vp2Mytaobao, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                if(i == 0){
                    tab.setText("猜你喜欢");
                }
                else if(i == 1){
                    tab.setText("我的收藏");
                }
                else if(i == 2){
                    tab.setText("我的评价");
                }
            }
        }).attach();





        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onResume() {
        Window window = ((MainActivity)getActivity()).getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        //直接设置。通过contextcompat更加安全的取色
        window.setStatusBarColor(ContextCompat.getColor(getContext(), R.color.statusbarcolor));
        super.onResume();
    }
}
