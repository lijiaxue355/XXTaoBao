package com.example.xxtaobao.message;


import static com.example.xxtaobao.message.model.listsss;
import static com.example.xxtaobao.message.model.mesHorRecyClassList;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.xxtaobao.Contract;
import com.example.xxtaobao.R;
import com.example.xxtaobao.adapters.MesHorRecyAdapter;
import com.example.xxtaobao.adapters.MesVerRecyAdapter;
import com.example.xxtaobao.classadapter.MesHorRecyClass;
import com.example.xxtaobao.classadapter.MesVerRecyClass;
import com.example.xxtaobao.databinding.MesMainFragmentBinding;

public class MesFragment extends Fragment implements Contract.view {
    MesMainFragmentBinding binding;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = MesMainFragmentBinding.inflate(inflater,container,false);
        present present = new present(new MesFragment(), new model());
        present.contact();
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        MesVerRecyAdapter adapter = new MesVerRecyAdapter(listsss);
        binding.recyVerMes.setAdapter(adapter);
        binding.recyVerMes.setLayoutManager(new LinearLayoutManager(getContext(), RecyclerView.VERTICAL,false));
        MesHorRecyAdapter adapter1 = new MesHorRecyAdapter(mesHorRecyClassList);
        binding.recyHorMes.setAdapter(adapter1);
        binding.recyHorMes.setLayoutManager(new LinearLayoutManager(getContext(),RecyclerView.HORIZONTAL,false));
        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void updateUi() {


    }
}
