package com.example.xxtaobao.mytaobao;

import static com.example.xxtaobao.home.BigVp2HeadFragment.list;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.xxtaobao.MainActivity;
import com.example.xxtaobao.ShopItem.ShopItemFragment;
import com.example.xxtaobao.adapters.SmallVp2BigRecyAdapter;
import com.example.xxtaobao.adapters.SmallVp2HeadAdapter;
import com.example.xxtaobao.classadapter.SmallVp2BigRecyClass;
import com.example.xxtaobao.databinding.ItemVp2CainixihuanFragmentBinding;

import java.text.FieldPosition;

public class GuessYouLikeFragment extends Fragment {
    ItemVp2CainixihuanFragmentBinding binding;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ItemVp2CainixihuanFragmentBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        binding = null;
        super.onDestroyView();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, RecyclerView.VERTICAL);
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

    }
}
