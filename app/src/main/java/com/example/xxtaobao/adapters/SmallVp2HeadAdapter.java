package com.example.xxtaobao.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.xxtaobao.home.BigVp2HeadFragment;

import java.util.List;

public class SmallVp2HeadAdapter extends FragmentStateAdapter {
   private final   List<Fragment> fragmentList;

    public SmallVp2HeadAdapter(@NonNull Fragment fragmentActivity, List<Fragment> list) {
        super(fragmentActivity);
        fragmentList = list;
    }


    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragmentList.get(position);
    }

    @Override
    public int getItemCount() {
        return fragmentList == null ? 0 : fragmentList.size();
    }
}
