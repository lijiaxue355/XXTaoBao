package com.example.xxtaobao.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.xxtaobao.databinding.Mainsmallicon1FragmentBinding;
import com.example.xxtaobao.databinding.MainsmalliconFragmentBinding;

public class ChildFIconVp2Fragment extends Fragment {
    MainsmalliconFragmentBinding binding;
    BigVp2HeadFragment.getMeasureHeightI getMeasureHeightI;
    public void setGetMeasureHeightI(BigVp2HeadFragment.getMeasureHeightI getMeasureHeightI1){
        getMeasureHeightI = getMeasureHeightI1;
    }
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding =  MainsmalliconFragmentBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        int height = view.getMeasuredHeight();
       if(getMeasureHeightI!=null){
           getMeasureHeightI.getMeasureHeights(0,height);
       }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
