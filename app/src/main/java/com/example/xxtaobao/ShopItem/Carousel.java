package com.example.xxtaobao.ShopItem;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.example.xxtaobao.R;
import com.example.xxtaobao.adapters.ShopItemVp2Adapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.LinkedList;
import java.util.List;

public class Carousel {
      private TabLayout tabLayout;
      private ViewPager2 mviewPager2;
      private List<Integer> list = new LinkedList<>();//新的大图片
      Handler handler = new Handler(Looper.getMainLooper());
      private Long AUTO_TIME = 1_500L;
      Context context;

    public Carousel(ViewPager2 mviewPager2, TabLayout tabLayout,Context context) {
        this.mviewPager2 = mviewPager2;
        this.tabLayout = tabLayout;
        this.context = context;
    }
    public void init(int[] resouce){
        for (int i : resouce) {
            list.add(i);
        }

        list.add(0,list.get(list.size() - 1));
        list.add(list.get(1));
        ShopItemVp2Adapter shopItemVp2Adapter = new ShopItemVp2Adapter(list);
        mviewPager2.setAdapter(shopItemVp2Adapter);
        mviewPager2.setCurrentItem(1,false);

        handler.removeCallbacks(autoPlayerRunable);
        handler.postDelayed(autoPlayerRunable,AUTO_TIME);

        new TabLayoutMediator(tabLayout, mviewPager2, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                if(i == 0 || i == list.size() - 1){
                    //tab.view是tab的根视图，但是仅仅只是api28+才能获取，手机得大于安卓9；
                    tab.view.setVisibility(View.GONE);
                }
                else{
                    View view = LayoutInflater.from(tabLayout.getContext()).inflate(R.layout.item_tablayout_shopitem,tabLayout,false);
                    @SuppressLint({"MissingInflatedId", "LocalSuppress"})
                    View view1 = view.findViewById(R.id.root_item_tablayout_shopitem);
                    ImageView imageView = view.findViewById(R.id.iv_item_tablayout_shopitem);
                    view1.setSelected(true);
                    imageView.setImageResource(list.get(i));
                    int width = dp2px(context,2f);
                    int height = dp2px(context,2.5f);
                    view1.setPadding(height,width,height,width);
                    tab.setCustomView(view);
                }
            }
        }).attach();


        mviewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            //实现手动
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);

                if(position == list.size() - 1){
                    mviewPager2.setCurrentItem(1,false);
                }
                if(position == 0){
                    mviewPager2.setCurrentItem(list.size() - 2,false);
                }
            }
            //自动


            @Override
            public void onPageScrollStateChanged(int state) {
                 if(state == ViewPager2.SCROLL_STATE_DRAGGING){
                     handler.removeCallbacks(autoPlayerRunable);
                 }
                 if(state == ViewPager2.SCROLL_STATE_IDLE){
                     handler.removeCallbacks(autoPlayerRunable);
                     handler.postDelayed(autoPlayerRunable,AUTO_TIME);
                 }





                super.onPageScrollStateChanged(state);
            }
        });
    }
    private  Runnable autoPlayerRunable = new Runnable() {
        @Override
        public void run() {
            int currenitem = mviewPager2.getCurrentItem();
            if(currenitem == list.size() - 2){
                mviewPager2.setCurrentItem(1,false);
            }
            else{
                mviewPager2.setCurrentItem(currenitem + 1);
            }
            handler.postDelayed(autoPlayerRunable,AUTO_TIME);
        }
    };
    public static int dp2px(Context context,Float dp){
        //context.getResources()是获取context的资源，所有类都是Context的子类
        //getDisplayMetrics()    是获取屏幕的资源，比如宽，高，比例
        //+0.5f  四舍五入取整
        int px = (int) (dp * context.getResources().getDisplayMetrics().density + 0.5f);
        return px;
    }
}
