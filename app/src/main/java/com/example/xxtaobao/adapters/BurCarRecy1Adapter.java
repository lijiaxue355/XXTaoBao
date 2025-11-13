package com.example.xxtaobao.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.xxtaobao.R;
import com.example.xxtaobao.classadapter.BuyCarProClass;
import com.example.xxtaobao.classadapter.BuyCarShopClass;

import org.w3c.dom.Text;

import java.math.BigDecimal;
import java.util.List;

public class BurCarRecy1Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder>{
    List<BuyCarShopClass> list;
    private  int TYPE_SHOP = 0;
    private  int TYPE_PRO = 1;
    private getAllCheckedAddCount getAllCheckedAddCount;
    private getbuycarShopItem getbuycarShopItem;
    public interface getAllCheckedAddCount{
        void getAllChecked(boolean ifs);
        void getAddCount(BigDecimal d);
    }
    public interface getbuycarShopItem{
        void showitem(BuyCarProClass buyCarProClass);
    }
    public void showitems(getbuycarShopItem getbuycarShopItem){
        this.getbuycarShopItem = getbuycarShopItem;
    }
    public void listen(getAllCheckedAddCount getAllCheckedAddCount) {
        this.getAllCheckedAddCount = getAllCheckedAddCount;
    }

    public BurCarRecy1Adapter(@NonNull Context context, List<BuyCarShopClass> list) {
        super();
        this.list = list;
    }

    @Override
    public int getItemViewType(int position) {
        int count = getItem(position);
        return count;
    }

    private int getItem(int position) {
        int count = 0;
        for (BuyCarShopClass shopClass : list) {
            if(count == position){
                return TYPE_SHOP;
            }
            count++;
            for (BuyCarProClass proClass : shopClass.getList()) {
                if(count == position){
                    return TYPE_PRO;
                }
                count++;
            }
        }
        return TYPE_PRO;
    }
    public  Object getPosition(int i){
        int count  = 0;
        for (BuyCarShopClass shopClass : list) {
            if(count == i){
                return shopClass;
            }
            count++;
            for (BuyCarProClass proClass : shopClass.getList()) {
                if(count == i){
                    return proClass;
                }
                count++;
            }
        }
        return null;
    }
    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       if(viewType==TYPE_SHOP){
           View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.buycars_recy_shop,parent,false);
           return new BurCarShopViewHolder(view);
       }
       else{
           View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.buycar_recy_product,parent,false);
           return new BurCarProViewHolder(view);
       }

    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Object item = getPosition(position);
        if(holder instanceof  BurCarShopViewHolder){
           ((BurCarShopViewHolder) holder).bind((BuyCarShopClass)item);
        }
        else{
            ((BurCarProViewHolder) holder).bind((BuyCarProClass)item);
        }
    }

    @Override
    public int getItemCount() {
        int count = 0;
        for (BuyCarShopClass aClass : list) {
            count++;
            count+=aClass.getList().size();
        }
        return count;
    }

    class BurCarShopViewHolder extends RecyclerView.ViewHolder{
        CheckBox shopCheckBox;
        TextView shopName;

        public BurCarShopViewHolder(@NonNull View itemView) {
            super(itemView);
            shopCheckBox = itemView.findViewById(R.id.cb_allchecked_buycarshopitem);
            shopName =  itemView.findViewById(R.id.tv_shopname_buycarshopitem);
        }
        public void bind(BuyCarShopClass item){
            shopName.setText(item.getShopName());
            //因为recycler的复用机制，先清除监听，然后再设置，因为设置checked状态也会有回调方法
            shopCheckBox.setOnCheckedChangeListener(null);
            shopCheckBox.setChecked(item.isChecked());
            shopCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                    item.setChecked(b);
                    for (BuyCarProClass proClass : item.getList()) {
                        proClass.setIschecked(b);
                    }
                    notifyDataSetChanged();
                    money();
                }


            });
        }

    }
  //见人是否全选以及更新总价钱
    public void money() {
        Double money = 0.0;
        boolean allchecked = true;
        BigDecimal bcount = new BigDecimal(money);
        for (BuyCarShopClass buyCarShopClass : list) {
            if(!buyCarShopClass.isChecked()){
               allchecked = false;
            }
            for (BuyCarProClass proClass : buyCarShopClass.getList()) {
                BigDecimal bigDecimal1 = new BigDecimal(proClass.getSmallVp2BigRecyClass().getMoney());
                 if(proClass.isIschecked()){
                     BigDecimal multiply = bigDecimal1.multiply(new BigDecimal(proClass.getId()));
                     bcount =  bcount.add(multiply);
                 }
            }
        }
          if(getAllCheckedAddCount!=null){
              getAllCheckedAddCount.getAddCount(bcount);
              getAllCheckedAddCount.getAllChecked(allchecked);
          }

    }

     class  BurCarProViewHolder extends RecyclerView.ViewHolder{
        CheckBox proCheckBox;
        ImageView imageView;
        TextView proname;
        TextView kuanshi;
        TextView jiage;
        View count;
        View moreCount;
        TextView  counttext;
        View add;
        View jian;
        EditText moddle;
        public BurCarProViewHolder(@NonNull View itemView) {
            super(itemView);
            proCheckBox = itemView.findViewById(R.id.cb_allchecked_buycarproitem);
            imageView =  itemView.findViewById(R.id.iv_proimage_buycarproitem);
            proname =  itemView.findViewById(R.id.ll_tv_proname_buycarproitem);
            kuanshi =  itemView.findViewById(R.id.tv_promes_buycarproitem);
            jiage =  itemView.findViewById(R.id.tv_promoney_buycarproitem);
            count = itemView.findViewById(R.id.cv_count_buycarproitem);
            moreCount = itemView.findViewById(R.id.con_morecount_buycarproitem);
            counttext = itemView.findViewById(R.id.tv_countadd_buycar);
            add = itemView.findViewById(R.id.cv_morecountadd_buycarproitem);
            jian = itemView.findViewById(R.id.cv_morecountjian_buycarproitem);
            moddle =  itemView.findViewById(R.id.et_morecounttext_buycarproitem);
        }
        public void clearViewHolder(){
            moddle.setText("1");
            moreCount.setVisibility(View.GONE);
            count.setVisibility(View.VISIBLE);
        }

        public void bind(BuyCarProClass item){
               imageView.setImageResource(item.getSmallVp2BigRecyClass().getImage_title());
               proname.setText(item.getSmallVp2BigRecyClass().getMaintext());
               kuanshi.setText(item.getPromes());
               jiage.setText(item.getSmallVp2BigRecyClass().getMoney());
               proCheckBox.setOnCheckedChangeListener(null);
               proCheckBox.setChecked(item.isIschecked());
               counttext.setText("×"+item.getId());
               count.setVisibility(View.VISIBLE);
               moreCount.setVisibility(View.GONE);
               count.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       count.setVisibility(View.GONE);
                       moreCount.setVisibility(View.VISIBLE);
                       moddle.setText(String.valueOf(item.getId()));
                   }
               });
               imageView.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       getbuycarShopItem.showitem(item);
                   }
               });
               proname.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       getbuycarShopItem.showitem(item);
                   }
               });
               kuanshi.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       getbuycarShopItem.showitem(item);
                   }
               });
               jiage.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {
                       getbuycarShopItem.showitem(item);
                   }
               });
               add.setOnClickListener(new View.OnClickListener() {
                       @Override
                       public void onClick(View view) {
                           item.setId(item.getId()+1);
                           moddle.setText(String.valueOf(item.getId()));
                           notifyDataSetChanged();
                           money();
                       }
               });


               jian.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(item.getId()==1){
                            Toast.makeText(view.getContext(), "该宝贝不能再减少了哦",Toast.LENGTH_SHORT).show();
                        }
                        else{
                            item.setId(item.getId()-1);
                            moddle.setText(String.valueOf(item.getId()));
                            notifyDataSetChanged();
                            money();
                        }

                    }
                });

               proCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                   @Override
                   public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                       item.setIschecked(b);
                       for (BuyCarShopClass buyCarShopClass : list) {
                           if(buyCarShopClass.getList().contains(item)){
                               buyCarShopClass.setChecked(buyCarShopClass.getList().stream().allMatch(BuyCarProClass::isIschecked));
                           }
                       }
                       notifyDataSetChanged();
                       money();
                   }
               });
        }
    }



}
