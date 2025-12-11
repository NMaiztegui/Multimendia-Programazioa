package eus.naroamaiztegui.livedata;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import eus.naroamaiztegui.livedata.databinding.FragmentTrainerBinding;
public class TrainerFragment extends Fragment {

    private FragmentTrainerBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,Bundle saveInstanceState) {

        return (binding=FragmentTrainerBinding.inflate(inflater,container,false)).getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle SavedInstanceState){
        super.onViewCreated(view, SavedInstanceState);
    }
}