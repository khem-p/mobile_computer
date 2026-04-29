package com.khem.exp_5;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.khem.exp_5.databinding.ActivityDashbordFragmentBinding;

public class DashboardFragment extends Fragment {

    private ActivityDashbordFragmentBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = ActivityDashbordFragmentBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        if (binding.textDashboard != null) {
            binding.textDashboard.setText("This is Dashboard Fragment");
        }

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}