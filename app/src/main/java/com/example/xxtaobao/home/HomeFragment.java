package com.example.xxtaobao.home;

import static com.google.android.material.tabs.TabLayout.MODE_SCROLLABLE;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.xxtaobao.MainActivity;
import com.example.xxtaobao.R;
import com.example.xxtaobao.adapters.BigVp2HeadAdapter;
import com.example.xxtaobao.databinding.HomepageFragmentBinding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.LinkedList;
import java.util.List;

public class HomeFragment extends Fragment {
    HomepageFragmentBinding bindings;
    List<Fragment> fragmentList = new LinkedList<>();
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        bindings = HomepageFragmentBinding.inflate(inflater,container,false);

        return bindings.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        Window window = getActivity().getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        //直接设置。通过contextcompat更加安全的取色
        window.setStatusBarColor(ContextCompat.getColor(getContext(),R.color.statusbarcolor));
        super.onViewCreated(view, savedInstanceState);
        for (int i = 0; i < 12; i++) {
            fragmentList.add(new BigVp2HeadFragment());
        }
        if(bindings == null){
            return ;
        }
        //这里已经创建tab了，不需要再addTab，如果是要新增才要add
        BigVp2HeadAdapter bigVp2HeadAdapter = new BigVp2HeadAdapter(this,fragmentList);
        bindings.vpMainhead.setAdapter(bigVp2HeadAdapter);
        bindings.tabHome.setTabMode(MODE_SCROLLABLE);
        new TabLayoutMediator(bindings.tabHome, bindings.vpMainhead, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                View view = View.inflate(getContext(),R.layout.normaliconhometab_tabview,null);
                TextView textView =  view.findViewById(R.id.tv_tab_selfview_1);
                switch (i){
                    case 1:
                        textView.setText("推荐");
                        break;
                    case 2:
                        tab.setCustomView(R.layout.buyiconhometab_tabview);
                        break;
                    case 3:
                        textView.setText("双11");
                        break;
                    case 4:
                        textView.setText("国补");
                        break;
                    case 5:
                        textView.setText("飞猪");
                        break;
                    case 6:
                        textView.setText("穿搭");
                        break;
                    case 7:
                        textView.setText("居家");
                        break;
                    case 8:
                        textView.setText("美食");
                        break;
                    case 9:
                        textView.setText("美妆");
                        break;
                    case 10:
                        textView.setText("运动");
                        break;
                    case 11:
                        textView.setText("户外");
                        break;
                    case 0:
                        textView.setText("关注");
                        break;
                }
                if(i != 2){
                    tab.setCustomView(view);
                }
            }
        }).attach();

    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        bindings = null;
    }
}
