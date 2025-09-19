package eus.naroamaiztegui.multicounter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import eus.naroamaiztegui.multicounter.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    private int kontAll = 0;

    private  int kontResult1 = 0;
    private  int kontResult2 = 0;
    private  int kontResult3 = 0;
    private  int kontResult4 = 0;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        /*Kontador 1*/
        binding.addBtn1.setOnClickListener(v -> {
            /*sumar +1 a su contador*/
            kontResult1++;
            binding.counter1.setText(String.valueOf(kontResult1));
            /*sumar +1 al contador total*/
            kontAll ++;
            binding.allcounter.setText(String.valueOf(kontAll));
        });
        binding.resetCounterBtn1.setOnClickListener(v->{
            /*restar al contador global */
            kontAll -= kontResult1;
            binding.allcounter.setText(String.valueOf(kontAll));
            /*poner a 0 el contador 1*/
            kontResult1 = 0;
            binding.counter1.setText(String.valueOf(kontResult1));
        });
        /*Kontador 2*/
        binding.addBtn2.setOnClickListener(v -> {
            /*sumar +1 a su contador*/
            kontResult2++;
            binding.counter2.setText(String.valueOf(kontResult2));
            /*sumar +1 al contador total*/
            kontAll ++;
            binding.allcounter.setText(String.valueOf(kontAll));
        });
        binding.resetCounterBtn2.setOnClickListener(v->{
            /*restar al contador global */
            kontAll -= kontResult2;
            binding.allcounter.setText(String.valueOf(kontAll));
            kontResult2=0;
            binding.counter2.setText(String.valueOf(kontResult2));
        });
        /*Kontador 3*/
        binding.addBtn3.setOnClickListener(v -> {
            /*sumar +1 a su contador*/
            kontResult3++;
            binding.counter3.setText(String.valueOf(kontResult3));
            /*sumar +1 al contador total*/
            kontAll ++;
            binding.allcounter.setText(String.valueOf(kontAll));
        });
        binding.resetCounterBtn3.setOnClickListener(v->{
            /*restar al contador global */
            kontAll -= kontResult3;
            binding.allcounter.setText(String.valueOf(kontAll));
            kontResult3=0;
            binding.counter3.setText(String.valueOf(kontResult3));
        });
        /*Kontador 4*/
        binding.addCounterBtn4.setOnClickListener(v -> {
            /*sumar +1 a su contador*/
            kontResult4++;
            binding.counter4.setText(String.valueOf(kontResult4));
            /*sumar +1 al contador total*/
            kontAll ++;
            binding.allcounter.setText(String.valueOf(kontAll));
        });
        binding.resetCounterBtn4.setOnClickListener(v->{
            /*restar al contador global */
            kontAll -= kontResult4;
            binding.allcounter.setText(String.valueOf(kontAll));
            kontResult4=0;
            binding.counter4.setText(String.valueOf(kontResult4));
        });

        /*Reset all*/
        binding.resetAllBtn.setOnClickListener(v->{
            kontAll=0;
            kontResult1=0;
            kontResult2=0;
            kontResult3=0;
            kontResult4=0;
            binding.allcounter.setText(String.valueOf(kontAll));
            binding.counter1.setText(String.valueOf(kontResult1));
            binding.counter2.setText(String.valueOf(kontResult2));
            binding.counter3.setText(String.valueOf(kontResult3));
            binding.counter4.setText(String.valueOf(kontResult4));
        });


    }
}