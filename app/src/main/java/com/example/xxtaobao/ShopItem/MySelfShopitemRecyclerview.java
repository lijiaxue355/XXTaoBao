package com.example.xxtaobao.ShopItem;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public class MySelfShopitemRecyclerview extends RecyclerView {
    public MySelfShopitemRecyclerview(@NonNull Context context) {
        super(context);
    }

    public MySelfShopitemRecyclerview(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MySelfShopitemRecyclerview(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {

        Log.d("RecyclerViewDebug", "原始heightSpec: " + MeasureSpec.toString(heightSpec));

        heightSpec = MeasureSpec.makeMeasureSpec(Integer.MAX_VALUE >> 2, MeasureSpec.AT_MOST);
        Log.d("RecyclerViewDebug", "修改后heightSpec: " + MeasureSpec.toString(heightSpec));

        super.onMeasure(widthSpec, heightSpec);

        Log.d("RecyclerViewDebug", "测量后高度: " + getMeasuredHeight());

//        heightSpec = MeasureSpec.makeMeasureSpec(Integer.MAX_VALUE >> 2,MeasureSpec.AT_MOST);
//        super.onMeasure(widthSpec, heightSpec);
    }
}
