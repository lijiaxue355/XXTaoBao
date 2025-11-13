package com.example.xxtaobao.home;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.xxtaobao.R;

public class MySelfFramelayout extends FrameLayout {
    ViewPager2 viewPager2;
    public MySelfFramelayout(@NonNull Context context) {
        super(context);
    }

    public MySelfFramelayout(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MySelfFramelayout(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
    //在xml文件inflate之后调用，这之后我们可以找到vp2的对象
    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        //我们需要找到vp2的实例，然后确定高度
        viewPager2 = findViewById(R.id.vp2_vp2vp2icon_head);
        setHeight();
    }

    private void setHeight() {
        if(viewPager2==null){
            return;
        }

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                post(()->{
                    updateheight(position);
                });
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                viewPager2.post(new Runnable() {
                    @Override
                    public void run() {
//                        if(state==ViewPager2.SCROLL_STATE_DRAGGING){
//                            ValueAnimator valueAnimator = ValueAnimator.ofInt(viewPager2.getHeight(),viewPager2.getHeight()+160);
//                            valueAnimator.setDuration(300);
//                            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
//                                @Override
//                                public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
//                                    ViewGroup.LayoutParams params = viewPager2.getLayoutParams();
//                                    int height =(int) valueAnimator.getAnimatedValue();
//                                    if(params != null){
//                                        params.height = height;
//                                        viewPager2.setLayoutParams(params);
//                                    }
//                                }
//                            });
//                            valueAnimator.start();
//                        }
//                        if(state==ViewPager2.SCROLL_STATE_SETTLING){
//                            ValueAnimator valueAnimator = ValueAnimator.ofInt(viewPager2.getHeight(),viewPager2.getHeight()-160);
//                            valueAnimator.setDuration(300);
//                            valueAnimator.start();
//                        }
                    }
                });
            }
        });
    }

    private void updateheight(int position) {
        if(viewPager2==null){
            return;
        }
        View childAt = viewPager2.getChildAt(0);
        if(! (childAt instanceof RecyclerView)){
            return;
        }
        ViewGroup.LayoutParams params = viewPager2.getLayoutParams();
        RecyclerView recyclerView = (RecyclerView) childAt;
        RecyclerView.ViewHolder viewHolder = recyclerView.findViewHolderForAdapterPosition(position);
        View item = viewHolder.itemView;
        int oldheight = item.getHeight();

        item.measure(MeasureSpec.makeMeasureSpec(getWidth(),MeasureSpec.EXACTLY),
                MeasureSpec.makeMeasureSpec(0,MeasureSpec.UNSPECIFIED));
        int newheight = item.getMeasuredHeight();
        if(params != null){
            params.height = newheight;
            viewPager2.setLayoutParams(params);
        }
    }
}
