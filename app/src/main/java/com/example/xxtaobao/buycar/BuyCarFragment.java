package com.example.xxtaobao.buycar;

import static com.example.xxtaobao.ShopItem.ShopItemFragment.shoplist;
import static com.example.xxtaobao.home.BigVp2HeadFragment.list;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.compose.foundation.relocation.BringIntoViewRequesterNode;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.xxtaobao.MainActivity;
import com.example.xxtaobao.ShopItem.ShopItemFragment;
import com.example.xxtaobao.adapters.BigVp2HeadAdapter;
import com.example.xxtaobao.adapters.BurCarRecy1Adapter;
import com.example.xxtaobao.adapters.SmallVp2BigRecyAdapter;
import com.example.xxtaobao.classadapter.BuyCarProClass;
import com.example.xxtaobao.classadapter.BuyCarShopClass;
import com.example.xxtaobao.classadapter.SmallVp2BigRecyClass;
import com.example.xxtaobao.databinding.BuycarFragmentBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.math.BigDecimal;

public class BuyCarFragment extends Fragment {
    BuycarFragmentBinding binding;
    BurCarRecy1Adapter burCarRecy1Adapter;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding  = BuycarFragmentBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        burCarRecy1Adapter = new BurCarRecy1Adapter(getContext(),shoplist);
        binding.recy1Buycaritem.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.VERTICAL,false));
        binding.recy1Buycaritem.setAdapter(burCarRecy1Adapter);
        if(shoplist.isEmpty()){
               binding.rvWuBuycar.setVisibility(View.VISIBLE);
              binding.llYouBuycar.setVisibility(View.GONE);
               binding.ivKonggouwuche.setVisibility(View.VISIBLE);
        }
        burCarRecy1Adapter.listen(new BurCarRecy1Adapter.getAllCheckedAddCount() {
            @Override
            public void getAllChecked(boolean ifs) {
                binding.cbAllcheckedBuycar.setChecked(ifs);
            }

            @Override
            public void getAddCount(BigDecimal d) {
                binding.tvMoneyBuycar.setText(d.toString());
            }
        });
        burCarRecy1Adapter.showitems(new BurCarRecy1Adapter.getbuycarShopItem() {
            @Override
            public void showitem(BuyCarProClass buyCarProClass) {
                Log.d("waswy","swyaw");
                ShopItemFragment shopItemFragment = new ShopItemFragment(buyCarProClass.getSmallVp2BigRecyClass());
                ((MainActivity)getActivity()).repalceMainactivityToShopitemFragment(shopItemFragment);
            }
        });
        binding.cbAllcheckedBuycar.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                for (BuyCarShopClass shopClass : shoplist) {
                    shopClass.setChecked(b);
                    for (BuyCarProClass proClass : shopClass.getList()) {
                        proClass.setIschecked(b);
                    }
                }
                burCarRecy1Adapter.notifyDataSetChanged();
                burCarRecy1Adapter.money();
            }
        });
        binding.cvCountBuycar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, RecyclerView.VERTICAL);
        binding.rvWuBuycar.setLayoutManager(staggeredGridLayoutManager);
        StaggeredGridLayoutManager.LayoutParams  layoutParams= (StaggeredGridLayoutManager.LayoutParams) staggeredGridLayoutManager.generateDefaultLayoutParams();
        layoutParams.height = StaggeredGridLayoutManager.LayoutParams.WRAP_CONTENT;
        layoutParams.width = StaggeredGridLayoutManager.LayoutParams.MATCH_PARENT;
        SmallVp2BigRecyAdapter recyAdapter = new SmallVp2BigRecyAdapter(list,layoutParams);
        binding.rvWuBuycar.setAdapter(recyAdapter);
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
        StaggeredGridLayoutManager staggeredGridLayoutManagers = new StaggeredGridLayoutManager(2, RecyclerView.VERTICAL);
        binding.rvYouBuycar.setLayoutManager(staggeredGridLayoutManagers);
        StaggeredGridLayoutManager.LayoutParams  layoutParamss= (StaggeredGridLayoutManager.LayoutParams) staggeredGridLayoutManager.generateDefaultLayoutParams();
        layoutParams.height = StaggeredGridLayoutManager.LayoutParams.WRAP_CONTENT;
        layoutParams.width = StaggeredGridLayoutManager.LayoutParams.MATCH_PARENT;
        SmallVp2BigRecyAdapter recyAdapters = new SmallVp2BigRecyAdapter(list,layoutParamss);
        binding.rvYouBuycar.setAdapter(recyAdapters);

        recyAdapters.setOnItemLisener(new SmallVp2BigRecyAdapter.onItemLisener() {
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
        binding.cvCountBuycar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new MaterialAlertDialogBuilder(getContext()).setTitle("提示")
                        .setMessage("确认购买嘛").setPositiveButton("确认", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i)
                            {
                                boolean ischeckedd = true;
                                for (BuyCarShopClass buyCarShopClass : shoplist) {
                                    if(buyCarShopClass.isChecked()){
                                        for (int i1 = 0; i1 < buyCarShopClass.getList().size(); i1++) {
                                            if(buyCarShopClass.getList().get(i1).isIschecked()){
                                                ischeckedd = false;
                                            }
                                        }
                                    }
                                }
                                if(!ischeckedd){
                                    Toast.makeText(getContext(),"恭喜您~购买成功啦~",Toast.LENGTH_SHORT).show();

                                    for (int i1 = shoplist.size() -1 ; i1 >= 0; i1--) {

                                        for (int i2 =  shoplist.get(i1).getList().size() -1;
                                             i2 >= 0; i2--) {
                                            Log.d("ljxljx",""+shoplist.size()+"i2:"+i2);
                                             if(shoplist.get(i1).getList().get(i2).isIschecked()){
                                                 shoplist.get(i1).getList().get(i2).setId(1);
                                                 shoplist.get(i1).getList().remove(i2);
                                                 if(shoplist.get(i1).getList().isEmpty()){
                                                     shoplist.remove(i1);
                                                 }

                                             }
//                                            binding.recy1Buycaritem.findViewHolderForAdapterPosition(burCarRecy1Adapter.getPosition());
                                        }
                                    }
//                                for (BuyCarShopClass buyCarShopClass : shoplist) {
//                                    for (BuyCarProClass buyCarProClass : buyCarShopClass.getList()) {
//                                        buyCarProClass.setId(1);
//                                        binding.recy1Buycaritem.findViewHolderForAdapterPosition(i);
//                                    }
//                                }
                                    if(shoplist.isEmpty()){
                                        binding.rvWuBuycar.setVisibility(View.VISIBLE);
                                        binding.llYouBuycar.setVisibility(View.GONE);
                                        binding.ivKonggouwuche.setVisibility(View.VISIBLE);
                                    }
                                    burCarRecy1Adapter.notifyDataSetChanged();
                                    burCarRecy1Adapter.money();
                                    binding.cbAllcheckedBuycar.setChecked(false);
                                }
                                else{
                                    Toast.makeText(getContext(),"您都没选商品(怒)",Toast.LENGTH_SHORT).show();
                                }
                            }
                        }).setNegativeButton("再想想", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Toast.makeText(getContext(),"已取消",Toast.LENGTH_SHORT).show();
                            }
                        }).show();
            }
        });


    }
    public void tonotify(){
        binding.rvWuBuycar.setVisibility(View.GONE);
        binding.llYouBuycar.setVisibility(View.VISIBLE);
        binding.ivKonggouwuche.setVisibility(View.GONE);
        Log.d("ljxdtb","dd"+shoplist.get(0).getShopName());
        burCarRecy1Adapter.notifyDataSetChanged();
        burCarRecy1Adapter.money();

    }
    @Override
    public void onDestroyView() {
        binding = null;
        super.onDestroyView();
    }
}
