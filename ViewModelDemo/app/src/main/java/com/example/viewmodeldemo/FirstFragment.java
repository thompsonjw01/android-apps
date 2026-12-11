package com.example.viewmodeldemo;

import androidx.lifecycle.ViewModelProvider;
import androidx.annotation.Nullable;
import java.util.Locale;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.viewmodeldemo.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;
    private MainViewModel viewModel;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.resultText.setText(String.format(Locale.ENGLISH, "%.2f", viewModel.getResult()));

        binding.convertButton.setOnClickListener(v -> {
            if (!binding.dollarText.getText().toString().equals("")){
                viewModel.setAmount(String.format(Locale.ENGLISH, "%s", binding.dollarText.getText()));
                binding.resultText.setText(String.format(Locale.ENGLISH, "%.2f", viewModel.getResult()));
            } else {
                binding.resultText.setText("No Value");
            }
        });
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}