package com.example.xxtaobao.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.xxtaobao.home.HomeFragment;
import com.example.xxtaobao.mytaobao.MyTaoBaoFragment;

import java.util.List;

public class BigVp2HeadAdapter extends FragmentStateAdapter {
    private final List<Fragment> fragmentList;

    public BigVp2HeadAdapter(@NonNull HomeFragment fragmentActivity, List<Fragment> list) {
        super(fragmentActivity);
        fragmentList = list;
    }

    public BigVp2HeadAdapter(MyTaoBaoFragment myTaoBaoFragment, List<Fragment> fragmentList) {
        super(myTaoBaoFragment);
        this.fragmentList = fragmentList;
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
