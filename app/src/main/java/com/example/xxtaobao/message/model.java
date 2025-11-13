package com.example.xxtaobao.message;

import com.example.xxtaobao.Contract;
import com.example.xxtaobao.R;
import com.example.xxtaobao.classadapter.MesHorRecyClass;
import com.example.xxtaobao.classadapter.MesVerRecyClass;

import java.util.LinkedList;
import java.util.List;

public class model implements Contract.model {
    public static   List<MesVerRecyClass> listsss;
    public static List<MesHorRecyClass> mesHorRecyClassList;


    @Override
    public void add() {
        listsss = new LinkedList<>();
        mesHorRecyClassList = new LinkedList<>();
        //int count, int img, String mes, String name, String time
        listsss.add(new MesVerRecyClass(2, R.drawable.xuzhaoru,"我今晚要看五个小时飞书","某空","6:66"));
        listsss.add(new MesVerRecyClass(0, R.drawable.title,"小猫喜欢谁就粘着谁","雪雪MA女魔头","4:10"));
        listsss.add(new MesVerRecyClass(3, R.drawable.title4,"嘻嘻，学啥呢","[○･｀Д´･ ○]","3:00"));
        listsss.add(new MesVerRecyClass(2, R.drawable.title5,"我要写算法题","知识学爆","19:10"));
        listsss.add(new MesVerRecyClass(0, R.drawable.title3,"舍友别打游戏啦","豆鲨包","2:22"));
        listsss.add(new MesVerRecyClass(10, R.drawable.title2,"我要仅退款！申请客服介入，你完蛋啦！","马孔多的炼金术士","15:09"));
        listsss.add(new MesVerRecyClass(2, R.drawable.title5,"我要写算法题","知识学爆","19:10"));
        listsss.add(new MesVerRecyClass(0, R.drawable.title3,"舍友别打游戏啦","豆鲨包","2:22"));
        listsss.add(new MesVerRecyClass(10, R.drawable.title2,"我要仅退款！申请客服介入，你完蛋啦！","马孔多的炼金术士","15:09"));
        listsss.add(new MesVerRecyClass(2, R.drawable.xuzhaoru,"我今晚要看五个小时飞书","某空","6:66"));
        listsss.add(new MesVerRecyClass(0, R.drawable.title,"小猫喜欢谁就粘着谁","雪雪MA女魔头","4:10"));
        listsss.add(new MesVerRecyClass(3, R.drawable.title4,"嘻嘻，学啥呢","[○･｀Д´･ ○]","3:00"));
        mesHorRecyClassList.add(new MesHorRecyClass("#57B4F6",R.drawable.meswuliu,"物流"));
        mesHorRecyClassList.add(new MesHorRecyClass("#FB7A40",R.drawable.messhouhou,"售后"));
        mesHorRecyClassList.add(new MesHorRecyClass("#F6B250",R.drawable.mestixing,"提醒"));
        mesHorRecyClassList.add(new MesHorRecyClass("#FB50B2",R.drawable.meshudong,"互动"));
        mesHorRecyClassList.add(new MesHorRecyClass("#F54954",R.drawable.mesyouhui,"优惠"));
        mesHorRecyClassList.add(new MesHorRecyClass("#FD6281",R.drawable.meszanping,"赞评"));
        mesHorRecyClassList.add(new MesHorRecyClass("#57B4F6",R.drawable.mesqita,"其他"));

    }
}
