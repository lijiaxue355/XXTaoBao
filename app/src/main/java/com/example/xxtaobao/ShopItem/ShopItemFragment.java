package com.example.xxtaobao.ShopItem;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Layout;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Adapter;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.xxtaobao.MainActivity;
import com.example.xxtaobao.R;
import com.example.xxtaobao.Utils;
import com.example.xxtaobao.adapters.ShopItemRecyAdapter;
import com.example.xxtaobao.adapters.ShopItemVp2Adapter;
import com.example.xxtaobao.classadapter.BuyCarProClass;
import com.example.xxtaobao.classadapter.BuyCarShopClass;
import com.example.xxtaobao.classadapter.SmallVp2BigRecyClass;
import com.example.xxtaobao.databinding.ShopitemMainFragmentBinding;
import com.google.android.material.appbar.AppBarLayout;

import java.util.LinkedList;
import java.util.List;

public class ShopItemFragment extends Fragment {
    ShopitemMainFragmentBinding binding;
    SmallVp2BigRecyClass smallVp2BigRecyClass;
    public static List<BuyCarShopClass> shoplist = new LinkedList<>();
    Boolean ifstar = false;

    public ShopItemFragment(SmallVp2BigRecyClass smallVp2BigRecyClass) {
        this.smallVp2BigRecyClass = smallVp2BigRecyClass;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ShopitemMainFragmentBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        List<Integer> list = new LinkedList<>();

        Utils.getVp2bigrecyList(smallVp2BigRecyClass.getMaintext(), list);
        int[] lists = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            lists[i] = list.get(i);
        }
        Carousel carousel = new Carousel(binding.vp2ShopitemMain,binding.tablayoutShopitemMain,getContext());
        carousel.init(lists);
        List<Integer> listcontent = new LinkedList<>();
        Intent intent = new Intent();
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        intent.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
        Utils.getVp2bigrecyContentList(smallVp2BigRecyClass.getMaintext(), listcontent);
        ShopItemRecyAdapter adapter = new ShopItemRecyAdapter(listcontent,getContext());
        binding.recyShopitem.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyShopitem.setAdapter(adapter);
        binding.tvNamefirShopitem.setText("曼基康矮脚蓝金紫金金渐层起司矮脚猫小短腿猫幼猫曼基康毛宠物猫");
        binding.tvRedmoneyShopitem.setText("2800");
        binding.tvRedonetotwomoneyShopitem.setText("2000/");
        binding.tvNamefirShopitem.post(new Runnable() {
            @Override
            public void run() {
                Layout layout = binding.tvNamefirShopitem.getLayout();
                if(layout!=null){
                    int lineEnd = layout.getLineEnd(0);
                    if(lineEnd < smallVp2BigRecyClass.getMaintext().length()){
                        String mes = smallVp2BigRecyClass.getMaintext().substring(lineEnd);
                        binding.tvNamesecShopitem.setText(mes);
                    }

                }
            }
        });

        //收藏

        binding.btnStarShopitem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!ifstar){




                    binding.ivShoucangBottomshoptiem.setImageResource(R.drawable.shoucang2);
                    ifstar = true;
                    Toast.makeText(getContext(),"恭喜，宝贝收藏成功",Toast.LENGTH_SHORT).show();
                }else{
                    binding.ivShoucangBottomshoptiem.setImageResource(R.drawable.weishoucang);
                    Toast.makeText(getContext(),"取消宝贝收藏成功",Toast.LENGTH_SHORT).show();
                    ifstar = false;
                }
            }
        });
        binding.cvBuycarBottomshoptiem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean ispro = false;
                //没有店铺没有商品
                //有这个商品的店铺，但没有商品
                //有这个商品
                //先看看有无商品。，有商品肯定有店，无商品看看是不是有店
                boolean isshop = false;
                for (BuyCarShopClass buyCarShopClass : shoplist) {
                    if(smallVp2BigRecyClass.getDianpu().equals(buyCarShopClass.getShopName())){
                        if(buyCarShopClass.getList().stream().anyMatch(buyCarProClass->buyCarProClass.getSmallVp2BigRecyClass()
                                .equals(smallVp2BigRecyClass))){
                            for (BuyCarProClass proClass : buyCarShopClass.getList()) {
                                if(proClass.getSmallVp2BigRecyClass().equals(smallVp2BigRecyClass)){
                                    proClass.setId(proClass.getId()+1);
                                    break;
                                }
                            }
                            Log.d("ljxdtb","prosame"+buyCarShopClass.getId());
                              isshop = true;
                        }else {
                            Log.d("ljxdtb","sameshop");
                            ispro = true;
                            BuyCarProClass buyCarProClass =  new BuyCarProClass(1,
                                    false,smallVp2BigRecyClass.getKuanshi(),smallVp2BigRecyClass);
                            buyCarShopClass.getList().add(buyCarProClass);

                           }
                        }
                    }
                if(!isshop && !ispro){
                    Log.d("ljxdtb","ds");
                    List<BuyCarProClass> list1 = new LinkedList<>();
                    list1.add(new BuyCarProClass(1,false, smallVp2BigRecyClass.getKuanshi(),smallVp2BigRecyClass));
                    BuyCarShopClass buyCarShopClass = new BuyCarShopClass(1,false
                            ,list1, smallVp2BigRecyClass.getDianpu());
                    shoplist.add(buyCarShopClass);
                }
//                    if(buyCarShopClass.getList().stream().anyMatch(buyCarProClass -> buyCarProClass.getSmallVp2BigRecyClass()
//                            .equals(smallVp2BigRecyClass))){
//                        //不能加到List中
//                        //购物车数量+1，而且得重新计算，这个可以放在适配器中左
//                        ispro = true;
//                    }
//                    Log.d("ljxAtb","ispro:"+ispro);
//                    Log.d("ljxAtb","smallVp2BigRecyClass.getDianpu():"+smallVp2BigRecyClass.getKuanshi());
//                    Log.d("ljxAtb","buyCarShopClass.getShopName():"+buyCarShopClass.getList().get(0).getSmallVp2BigRecyClass());
//                    if(!ispro && smallVp2BigRecyClass.getDianpu().equals(buyCarShopClass.getShopName()) ){
//                        isshop = true;
//                        BuyCarProClass buyCarProClass =  new BuyCarProClass(buyCarShopClass.getId()+1,
//                                false,smallVp2BigRecyClass.getKuanshi(),smallVp2BigRecyClass);
//                        buyCarShopClass.getList().add(buyCarProClass);
//                        Log.d("ljxdtb","size:"+buyCarShopClass.getList().size());
//                    }
//                }
                ((MainActivity) requireActivity()).senddata();
                Toast.makeText(getContext(),"成功加入购物车",Toast.LENGTH_SHORT).show();
            }
        });
//        Glide.with(getContext()).load(listcontent.get(0)).into(binding.ivShopitem0);
//        Glide.with(getContext()).load(listcontent.get(1)).into(binding.ivShopitem1);
//        Glide.with(getContext()).load(listcontent.get(2)).into(binding.ivShopitem2);
//        Glide.with(getContext()).load(listcontent.get(3)).into(binding.ivShopitem3);
//        Glide.with(getContext()).load(listcontent.get(4)).into(binding.ivShopitem4);
//        Glide.with(getContext()).load(listcontent.get(5)).into(binding.ivShopitem5);
//        Glide.with(getContext()).load(listcontent.get(6)).into(binding.ivShopitem6);
//        Glide.with(getContext()).load(listcontent.get(7)).into(binding.ivShopitem7);
//        Glide.with(getContext()).load(listcontent.get(8)).into(binding.ivShopitem8);
//        Glide.with(getContext()).load(listcontent.get(9)).into(binding.ivShopitem9);
//        Glide.with(getContext()).load(listcontent.get(10)).into(binding.ivShopitem10);
//        Glide.with(getContext()).load(listcontent.get(11)).into(binding.ivShopitem11);
//        Glide.with(getContext()).load(listcontent.get(12)).into(binding.ivShopitem12);
        binding.backShopitemMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(getActivity() instanceof MainActivity){
                    ((MainActivity) getActivity()).comeBottomNagavitionView();
                }
                getParentFragmentManager().popBackStack();

            }
        });
//        binding.ivShopitem0.setImageResource(listcontent.get(1));
//        binding.ivShopitem1.setImageResource(listcontent.get(1));
//        binding.ivShopitem2.setImageResource(listcontent.get(2));
//        binding.ivShopitem3.setImageResource(listcontent.get(3));
//        binding.ivShopitem4.setImageResource(listcontent.get(4));
//        binding.ivShopitem5.setImageResource(listcontent.get(5));
//        binding.ivShopitem6.setImageResource(listcontent.get(6));
//        binding.ivShopitem7.setImageResource(listcontent.get(7));
//        binding.ivShopitem8.setImageResource(listcontent.get(8));
//        binding.ivShopitem9.setImageResource(listcontent.get(9));
//        binding.ivShopitem10.setImageResource(listcontent.get(10));
//        binding.ivShopitem11.setImageResource(listcontent.get(11));
//        binding.ivShopitem12.setImageResource(listcontent.get(12));
//        binding.ivShopitem13.setVisibility(View.GONE);

       binding.appbarlayoutShopitem.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
           @Override
           public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
               int height = binding.appbarlayoutShopitem.getTotalScrollRange();
               float rato =(float) Math.abs(i)/ height;
               Log.d("swy",""+rato);
               Log.d("ljxxxxx","ddd");

               if(rato<0.3f){
                   Window window = getActivity().getWindow();
                   window.getDecorView().setSystemUiVisibility(
                           View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                                   | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                   );
                   window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                   window.setStatusBarColor(Color.TRANSPARENT);
                   binding.constraint0Shopitem.setBackgroundColor(Color.TRANSPARENT);
                   binding.cvShopitemsousuoMain.setVisibility(View.INVISIBLE);
                   binding.constraint1Shopitem.setVisibility(View.INVISIBLE);
               }
               else if(rato>0.3f&& rato<0.75f){
                   float newrato = (rato-0.3f)/0.45f;
                   Window  window = getActivity().getWindow();
                   window.setStatusBarColor(ContextCompat.getColor(getContext(), R.color.statusbarcolor));
                   binding.constraint0Shopitem.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.statusbarcolor));
                   binding.cvShopitemsousuoMain.setAlpha(newrato);
                   binding.constraint1Shopitem.setAlpha(newrato);
                   binding.cvShopitemsousuoMain.setVisibility(View.VISIBLE);
                   binding.constraint1Shopitem.setVisibility(View.VISIBLE);
               }
           }
       });


    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
