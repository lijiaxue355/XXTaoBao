package com.example.xxtaobao;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.graphics.Color;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.xxtaobao.ShopItem.ShopItemFragment;
import com.example.xxtaobao.adapters.ShopItemVp2Adapter;
import com.example.xxtaobao.buycar.BuyCarFragment;
import com.example.xxtaobao.databinding.ActivityMainBinding;
import com.example.xxtaobao.databinding.ShipingBinding;
import com.example.xxtaobao.home.HomeFragment;
import com.example.xxtaobao.message.MesFragment;
import com.example.xxtaobao.mytaobao.MyTaoBaoFragment;
import com.example.xxtaobao.shiping.ShiPingFragment;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    Window window;
    HomeFragment homeFragment;
    MesFragment mesFragment ;
    BuyCarFragment buyCarFragment ;
    Fragment currentFragment;
    MyTaoBaoFragment myTaoBaoFragment;
    ShiPingFragment shiPingFragment;
    public void senddata(){
        buyCarFragment.tonotify();
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        //得到window对象
        window = getWindow();
        //addflags得到允许设置状态栏颜色的属性
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        //直接设置。通过contextcompat更加安全的取色
        window.setStatusBarColor(ContextCompat.getColor(this,R.color.statusbarcolor));
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d("ljx","null1");
        setBottomNavigationView();
        Log.d("ljx","null");


        Log.d("ljx","null1");
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
            @Override
            public void onBackStackChanged() {
                if(getSupportFragmentManager().getBackStackEntryCount() == 0){

                    window.setStatusBarColor(ContextCompat.getColor(getBaseContext(), R.color.statusbarcolor));
                    binding.bnvHead.setVisibility(View.VISIBLE);
                    binding.bnvHead.setBackgroundColor(ContextCompat.getColor(getApplicationContext(),R.color.writebottom));
                }
            }
        });
    }
    public void repalceMainactivityToShopitemFragment(ShopItemFragment shopItemFragment){
        getSupportFragmentManager().beginTransaction().addToBackStack("shopitem").
                replace(R.id.main,shopItemFragment).commit();
        binding.bnvHead.setVisibility(View.GONE);
    }
    public void comebottomnagavitionview(boolean ljx){
        if(ljx){
            binding.bnvHead.setBackgroundColor(ContextCompat.getColor(this,R.color.bottom));
        }
    }
    public void comeBottomNagavitionView(){
        Log.d("ljxljx","come");
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        //直接设置。通过contextcompat更加安全的取色
        window.setStatusBarColor(ContextCompat.getColor(this,R.color.statusbarcolor));
        binding.bnvHead.setVisibility(View.VISIBLE);
        binding.bnvHead.setBackgroundColor(ContextCompat.getColor(this,R.color.writebottom));
    }
    private void setBottomNavigationView() {
        initBottomNavigationView();
        binding.bnvHead.setOnItemSelectedListener(menuItem -> {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            //直接设置。通过contextcompat更加安全的取色
            window.setStatusBarColor(ContextCompat.getColor(this,R.color.statusbarcolor));
            binding.bnvHead.setBackgroundColor(ContextCompat.getColor(this,R.color.writebottom));

            if(menuItem.getItemId()==R.id.fristpage_menu_bnv_head){
                binding.bnvHead.setBackgroundColor(ContextCompat.getColor(this,R.color.writebottom));
                if(binding.bnvHead.getVisibility()== View.GONE){
                    binding.bnvHead.setVisibility(View.VISIBLE);
                }
                replaceBottomNavigationView(homeFragment);
            }else if(menuItem.getItemId()==R.id.buycar_menu_bnv_head){
                binding.bnvHead.setBackgroundColor(ContextCompat.getColor(this,R.color.writebottom));
                replaceBottomNavigationView(buyCarFragment);
            }else if(menuItem.getItemId()==R.id.message_menu_bnv_head){
                replaceBottomNavigationView(mesFragment);
                binding.bnvHead.setBackgroundColor(ContextCompat.getColor(this,R.color.writebottom));
            }else if(menuItem.getItemId()==R.id.mytaobao_menu_bnv_head){
                binding.bnvHead.setBackgroundColor(ContextCompat.getColor(this,R.color.writebottom));
                window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                //直接设置。通过contextcompat更加安全的取色
                window.setStatusBarColor(ContextCompat.getColor(this,R.color.statusbarcolor));
                replaceBottomNavigationView(myTaoBaoFragment);
            }else {
                window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                //直接设置。通过contextcompat更加安全的取色
                window.setStatusBarColor(ContextCompat.getColor(this,R.color.black));
                replaceBottomNavigationView(shiPingFragment);
            }
            return true;
             }
        );
    }

    private void replaceBottomNavigationView(Fragment homeFragment) {
        if(homeFragment != currentFragment){
            getSupportFragmentManager().beginTransaction().hide(currentFragment).show(homeFragment).commit();
        }
        currentFragment = homeFragment;
    }

    private void initBottomNavigationView() {
        homeFragment = new HomeFragment();
        mesFragment = new MesFragment();
        buyCarFragment = new BuyCarFragment();
         myTaoBaoFragment = new MyTaoBaoFragment();
         shiPingFragment = new ShiPingFragment();
        currentFragment = homeFragment;

        getSupportFragmentManager().beginTransaction().add(R.id.fl_head,currentFragment).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.fl_head,mesFragment).hide(mesFragment).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.fl_head,buyCarFragment).hide(buyCarFragment).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.fl_head,myTaoBaoFragment).hide(myTaoBaoFragment).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.fl_head,shiPingFragment).hide(shiPingFragment).commit();
    }


}