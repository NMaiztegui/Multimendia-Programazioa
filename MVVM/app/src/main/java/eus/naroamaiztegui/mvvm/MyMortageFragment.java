package eus.naroamaiztegui.mvvm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import eus.naroamaiztegui.mvvm.databinding.FragmentMyMortageBinding;

/**
 * Fragment encargado de mostrar la interfaz del simulador de hipotecas.
 *
 * - Permite al usuario introducir el capital y el plazo.
 * - Llama al ViewModel para realizar el cálculo.
 * - Observa los resultados y posibles errores para actualizar la interfaz automáticamente.
 */
public class MyMortageFragment extends Fragment {

    // Binding para acceder a los elementos del layout sin usar findViewById().
    private FragmentMyMortageBinding binding;

    /**
     * Se ejecuta al crear la vista del fragmento.
     * Infla el layout XML asociado (fragment_my_mortage.xml)
     * y devuelve la vista raíz.
     */
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Se crea el objeto de binding que conecta el código Java con el XML.
        binding = FragmentMyMortageBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    /**
     * Se ejecuta una vez que la vista ya está creada y lista para usarse.
     * Aquí se inicializa el ViewModel, se configuran los listeners de botones
     * y se observan los LiveData.
     */
    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Obtiene (o crea si no existe) una instancia del ViewModel asociada a este fragmento.
        // El ViewModel maneja la lógica de negocio y conserva los datos ante cambios de configuración.
        final MyMortgageViewModel myMortgageViewModel = new ViewModelProvider(this).get(MyMortgageViewModel.class);

        // --- BOTÓN DE CÁLCULO ---
        // Cuando el usuario presiona "Calcular":
        // 1. Lee los datos introducidos (capital y plazo)
        // 2. Los convierte a número
        // 3. Llama al método calculate() del ViewModel si no ha habido errores de conversión.
        binding.calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean error = false;
                double capital = 0;
                int deadline= 0;
                try {
                    capital = Double.parseDouble(binding.capital.getText().toString());
                } catch (Exception e){
                    binding.capital.setError("Introduce a number");
                    error = true;
                }
                try {
                    deadline = Integer.parseInt(binding.deadline.getText().toString());
                } catch (Exception e){
                    binding.deadline.setError("Introduce a number");
                    error = true;
                }
                if (!error) {
                    myMortgageViewModel.calculate(capital, deadline);
                }

            }
        });

        // --- OBSERVADORES DE LiveData ---

        // 1️ Observa el resultado del cálculo (pago mensual)
        // Cada vez que el ViewModel publica un nuevo valor en 'payment',
        // este bloque se ejecuta automáticamente para actualizar la interfaz.
        myMortgageViewModel.payment.observe(getViewLifecycleOwner(), new Observer<Double>() {
            @Override
            public void onChanged(Double payment) {
                if (payment != null) {
                    binding.payment.setText(String.format("%.2f €", payment));
                } else {
                    binding.payment.setText("");
                }
            }
        });

        // 2️ Observa si hay error en el capital introducido.
        // Si el valor no cumple el mínimo, se muestra un mensaje en el campo correspondiente.
        myMortgageViewModel.errorCapital.observe(getViewLifecycleOwner(), new Observer<Double>() {
            @Override
            public void onChanged(Double minimumCapital) {
                if (minimumCapital != null) {
                    binding.capital.setError("The capital cannot be less than " + minimumCapital + " €");
                } else {
                    binding.capital.setError(null); // Limpia el error si se corrige.
                }
            }
        });

        // 3 Observa si hay error en el plazo introducido.
        // Muestra un error en el campo correspondiente si el valor es inferior al mínimo.
        myMortgageViewModel.errorDeadline.observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer minimumDeadline) {
                if (minimumDeadline != null) {
                    binding.deadline.setError("The deadline cannot be less than " + minimumDeadline + " years");
                } else {
                    binding.deadline.setError(null);
                }
            }
        });
        myMortgageViewModel.calculating.observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean calculating) {
                if (calculating) {
                    binding.calculating.setVisibility(View.VISIBLE);
                    binding.payment.setVisibility(View.GONE);
                } else {
                    binding.calculating.setVisibility(View.GONE);
                    binding.payment.setVisibility(View.VISIBLE);
                }
            }
        });
    }
}
