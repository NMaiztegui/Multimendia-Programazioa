package eus.naroamaiztegui.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import eus.naroamaiztegui.fragments.databinding.FragmentOnboarding1Binding;
import eus.naroamaiztegui.fragments.databinding.FragmentOnboarding2Binding;

public class Onboarding2Fragment extends Fragment {

    private FragmentOnboarding2Binding binding;
    private NavController navController;
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentOnboarding2Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        navController = Navigation.findNavController(view);
        binding.btnNext.setOnClickListener(V-> {
            //navigate to onboarding2
            navController.navigate(R.id.action_onboarding2Fragment_to_homeFragment);
        });;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Clear the binding reference to prevent memory leaks
        binding = null;
    }
}