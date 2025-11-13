package com.example.xxtaobao.message;

import android.os.Handler;
import android.os.Looper;

import androidx.constraintlayout.widget.ConstraintSet;

import com.example.xxtaobao.Contract;

public class present implements Contract.present {
    private model model;
    static  boolean ifplace = false;
    private  MesFragment mesFragment;
    public present(MesFragment mesFragment, model model) {
        this.mesFragment = mesFragment;
        this.model = model;
    }

    @Override
    public void contact() {

       if(!ifplace){
           model.add();
       }
        ifplace = true;
    }
}
