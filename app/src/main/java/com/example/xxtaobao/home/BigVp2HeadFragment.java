package com.example.xxtaobao.home;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.NativeActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager2.widget.ViewPager2;

import com.example.xxtaobao.MainActivity;
import com.example.xxtaobao.R;
import com.example.xxtaobao.ShopItem.ShopItemFragment;
import com.example.xxtaobao.adapters.SmallVp2BigRecyAdapter;
import com.example.xxtaobao.adapters.SmallVp2BigShopRecyAdapter;
import com.example.xxtaobao.adapters.SmallVp2HeadAdapter;
import com.example.xxtaobao.classadapter.SmallVp2BigRecyClass;
import com.example.xxtaobao.classadapter.SmallVp2BigShopRecyClass;
import com.example.xxtaobao.databinding.Homebigviewpage2FragmentBinding;

import java.util.LinkedList;
import java.util.List;

public class BigVp2HeadFragment extends Fragment  {


    interface getMeasureHeightI{
        void getMeasureHeights(int position,int height);
    }
    Homebigviewpage2FragmentBinding binding;
    List<Fragment> FragmentList = new LinkedList<>();
    static List<SmallVp2BigShopRecyClass> shoplist = new LinkedList<>();
    public static List<SmallVp2BigRecyClass> list = new LinkedList<>();
    static {
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newmao,"萌宠好物","749"));
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newnainaikouhong,"抢爆款好价","2469"));
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newshoulian,"五折补贴","299"));
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newhuangjin,"大牌折上折","239"));
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newmaozi,"限时优惠","16.4"));
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newmao,"萌宠好物","749"));
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newnainaikouhong,"抢爆款好价","2469"));
        shoplist.add(new SmallVp2BigShopRecyClass(R.drawable.newshoulian,"五折补贴","299"));

        list.add(new SmallVp2BigRecyClass("已售2000+","官方立减15%", R.drawable.newyifu,
                true,true,false,"Lazy Didi奥斯汀少女香 典藏款小香公主裙收腰娃娃领蝴蝶结连衣裙","296","LazyDidi","连衣裙"));
        list.add(new SmallVp2BigRecyClass("全网热销200+","满9900减3900", R.drawable.newmao,
                false,true,false,"曼基康矮脚蓝金紫金金渐层起司矮脚猫小短腿猫幼猫曼基康毛宠物猫","2800","亦遇 cat","高远小猫咪一只"));
        list.add(new SmallVp2BigRecyClass("已售5000+","官方立减15%", R.drawable.newshoubiao,
                false,true,true,"【鞠婧祎同款】DAVENA蒂玮娜时来运转五芒星精致腕表送女友银色白皮带","1029","davena","银色白皮带"));
        list.add(new SmallVp2BigRecyClass("已售2000+","超级爆款", R.drawable.newdiorkouhong,
                false,true,true,"【双11礼遇】Dior迪奥魅惑丰唇蜜#001 润唇膏保湿焕亮嘟嘟唇01干枯玫瑰","380","Dior","01干枯玫瑰"));
        list.add(new SmallVp2BigRecyClass("已售3000+","官方立减15%", R.drawable.newbao,
                true,true,false,"CAEISL&KCLEL女包小众渐变流苏戴妃包女2025新款高级感手提斜挎包","142","CAEISL KCLEL","包包"));

        list.add(new SmallVp2BigRecyClass("已售1000+","百亿补贴", R.drawable.newshoulian,
                true,true,true,"Swarovski/施华洛世奇手链手镯女士时尚配饰百变魔链式品情侣礼物玫瑰金色","299","Swarovski","玫瑰金色"));
        list.add(new SmallVp2BigRecyClass("全网热销10万+","热销爆款", R.drawable.newnainaikouhong,
                false,true,false,"Chanel/香奈儿coco金管炫光唇膏口红152 148 90 106 144 70 92 68金管【152】冰糖柿子","262.96","Chanel","金管【152】冰糖柿子"));
        list.add(new SmallVp2BigRecyClass("已售9000+","百亿补贴", R.drawable.newhuangjin,
                true,true,true,"中国黄金珍尚银四叶草项链女新款足金吊坠金七夕送女友礼物1693轻版","418","苏宁易购官方旗舰店","轻版"));
        list.add(new SmallVp2BigRecyClass("已售9000+","官方立减15%", R.drawable.newhua,
                true,true,true,"新款梦幻渐变玫瑰花毯diy手工编制毛线花束毯子材料包送女友礼物梦幻粉玫瑰毯子材料","102","世纪美织旗舰店","梦幻粉玫瑰毯子材料"));


        list.add(new SmallVp2BigRecyClass("已售2000+","超级爆款", R.drawable.newdiorkouhong,
                false,true,true,"【双11礼遇】Dior迪奥魅惑丰唇蜜#001 润唇膏保湿焕亮嘟嘟唇022石榴红","380","Dior","022石榴红"));
        list.add(new SmallVp2BigRecyClass("已售5000+","官方立减15%", R.drawable.newshoubiao,
                false,true,true,"【鞠婧祎同款】DAVENA蒂玮娜时来运转五芒星精致腕表送女友玫金红带","1029","davena","玫金红带"));
        list.add(new SmallVp2BigRecyClass("已售2000+","超级爆款", R.drawable.newdiorkouhong,
                false,true,true,"【双11礼遇】Dior迪奥魅惑丰唇蜜#001 润唇膏保湿焕亮嘟嘟唇029 车厘子 釉彩","380","Dior","029 车厘子 釉彩"));
        list.add(new SmallVp2BigRecyClass("已售1000+","百亿补贴", R.drawable.newshoulian,
                true,true,true,"Swarovski/施华洛世奇手链手镯女士时尚配饰百变魔链式品情侣礼物白金色","299","Swarovski","白金色"));
        list.add(new SmallVp2BigRecyClass("全网热销10万+","热销爆款", R.drawable.newnainaikouhong,
                false,true,false,"Chanel/香奈儿coco金管炫光唇膏口红152 148 90 106 144 70 92 68金管【144】玫瑰奶茶","262.96","Chanel","金管【144】玫瑰奶茶"));
        list.add(new SmallVp2BigRecyClass("已售9000+","百亿补贴", R.drawable.newhuangjin,
                true,true,true,"中国黄金珍尚银四叶草项链女新款足金吊坠金七夕送女友礼物1693轻奢版","418","苏宁易购官方旗舰店","轻奢版"));
        list.add(new SmallVp2BigRecyClass("已售9000+","官方立减15%", R.drawable.newhua,
                true,true,true,"新款梦幻渐变玫瑰花毯diy手工编制毛线花束毯子材料包送女友礼物渐变星河蓝玫瑰毯子材料","102","世纪美织旗舰店","渐变星河蓝玫瑰毯子材料"));
    }
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding=  Homebigviewpage2FragmentBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        FragmentList.add(new ChildFIconVp2Fragment());
        FragmentList.add(new ChildSIconVp2Fragment());
        SmallVp2HeadAdapter adapter = new SmallVp2HeadAdapter(this,FragmentList);
        binding.vp2Vp2vp2iconHead.setAdapter(adapter);


        //getChildAt(0)所得到的page不是第一页，而是当前缓存页
        binding.vp2Vp2vp2iconHead.getChildAt(0).setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                    case MotionEvent.ACTION_MOVE:
                    case MotionEvent.ACTION_UP:
                        //通过view得到父布局，这是父布局里面的方法
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                        break;
                    case MotionEvent.ACTION_CANCEL:
                        view.getParent().requestDisallowInterceptTouchEvent(false);
                        break;
                    default:

                }
                //表示当前不消耗事件，让后面的touchevent去消耗事件
                return false;
            }
        });
        binding.recyHomeshopbigvp2.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()){
                    case  MotionEvent.ACTION_DOWN:
                    case MotionEvent.ACTION_MOVE:
                    case MotionEvent.ACTION_UP:
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                        break;
                    case MotionEvent.ACTION_CANCEL:
                        view.getParent().requestDisallowInterceptTouchEvent(false);
                        break;
                    default:
                }
                return false;
            }
        });
        binding.vp2Vp2vp2iconHead.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if(position==0){
                    binding.cvIdter0Homebigvp2.setCardBackgroundColor(Color.parseColor("#FF5203"));
                    binding.cvIdter1Homebigvp2.setCardBackgroundColor(Color.parseColor("#D3D3D3"));
                }
                else{
                    binding.cvIdter1Homebigvp2.setCardBackgroundColor(Color.parseColor("#FF5203"));
                    binding.cvIdter0Homebigvp2.setCardBackgroundColor(Color.parseColor("#D3D3D3"));
                }
            }
        });
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2,RecyclerView.VERTICAL);
        binding.recyHomebigvp2.setLayoutManager(staggeredGridLayoutManager);
        StaggeredGridLayoutManager.LayoutParams  layoutParams= (StaggeredGridLayoutManager.LayoutParams) staggeredGridLayoutManager.generateDefaultLayoutParams();
        layoutParams.height = StaggeredGridLayoutManager.LayoutParams.WRAP_CONTENT;
        layoutParams.width = StaggeredGridLayoutManager.LayoutParams.MATCH_PARENT;
        SmallVp2BigRecyAdapter recyAdapter = new SmallVp2BigRecyAdapter(list,layoutParams);
        binding.recyHomebigvp2.setAdapter(recyAdapter);
        recyAdapter.setOnItemLisener(new SmallVp2BigRecyAdapter.onItemLisener() {
            @Override
            public void onItemClickLisener(String shopname) {
                for (SmallVp2BigRecyClass smallVp2BigRecyClass : list) {
                    if(smallVp2BigRecyClass.getMaintext().equals(shopname)){
                        if(getActivity() instanceof MainActivity){
                            ShopItemFragment fragment = new ShopItemFragment(smallVp2BigRecyClass);
                            ((MainActivity) getActivity()).repalceMainactivityToShopitemFragment(fragment);
                        }
//                        ShopItemFragment fragment = new ShopItemFragment(smallVp2BigRecyClass);
//                        requireActivity().getSupportFragmentManager().beginTransaction()
//                                .addToBackStack(null).replace(R.id.main,fragment).commit();
                        break;
                    }
                }
            }

            @Override
            public void onItemLongClickLisener() {

            }
        });

        SmallVp2BigShopRecyAdapter recyAdapter1 = new SmallVp2BigShopRecyAdapter(shoplist);
        binding.recyHomeshopbigvp2.setAdapter(recyAdapter1);
        binding.recyHomeshopbigvp2.setLayoutManager(new LinearLayoutManager(getContext(),RecyclerView.HORIZONTAL,false));




    }

//   public void  getHeight(int position,int height){
//       Fragment fragment = FragmentList.get(position);
//       //获取fragment的根布局，这个根布局可以获得这个布局中的控件的实例，它的高度就是整个页面的高度
//       View view = fragment.getView();
//       Log.d("ljxxx","loads"+position);
//       //这里是把测量高度延迟：放到UI的消息队列中，等绘制完成之后再执行；
//       //因为如果没有经过测量和布局的流程，拿到的高度可能是0
//       if (view != null) {
//           Log.d("ljxxx","loads"+position);
//           view.post(()->{
//               Log.d("ljxxx","真实"+  height);
//               Log.d("ljxxx","之前"+binding.flVp2flbigHead.getHeight());
//               //获得真实高度,而后确定动画的范围
//               int measureHeight = height;
//               //确定动画的变化
//               ValueAnimator valueAnimator = ValueAnimator.ofInt(binding.flVp2flbigHead.getHeight(),measureHeight);
//               valueAnimator.setDuration(300);
//               //为了更加流畅，这个每一帧的回调，去更新UI
//               valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
//                   @Override
//                   public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
//                       Log.d("ljxxx","aaa");
//                       //得到当前帧的动画值
//                       int height = (int)valueAnimator.getAnimatedValue();
//                       //创建或修改 LayoutParams (布局规则)对象后，必须通过 setLayoutParams(params) 把新规则 “通知” 给控件，父布局才会按照新规则重新绘制控件。
//                       ViewGroup.LayoutParams params =  binding.flVp2flbigHead.getLayoutParams();
//                       params.height = height;
//                       binding.flVp2flbigHead.setLayoutParams(params);
//                   }
//               });
//               valueAnimator.start();
//           });
//       }
//   }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
