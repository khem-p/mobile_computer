package com.khem.exp_5;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.khem.exp_5.databinding.ActivityHomefragmentBinding;

public class homefragment extends Fragment {

    private ActivityHomefragmentBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = ActivityHomefragmentBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        if (binding.textHome != null) {
            binding.textHome.setText("This is Home Fragment");
        }

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}