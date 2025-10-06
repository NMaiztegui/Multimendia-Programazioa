package eus.naroamaiztegui.mvvm;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * ViewModel que gestiona la lógica de cálculo de hipoteca.
 *
 * - Guarda y gestiona datos para la interfaz de usuario (UI), evitando que se pierdan al rotar la pantalla.
 * - Ejecuta los cálculos en segundo plano para no bloquear la aplicación.
 * - Notifica automáticamente los resultados (o errores) mediante LiveData.
 */
public class MyMortgageViewModel extends AndroidViewModel {

    // Executor: herramienta que permite ejecutar tareas en segundo plano
    // evitando que la interfaz se congele durante operaciones costosas.
    Executor executor;
    // Instancia del simulador de hipotecas encargado del cálculo real.
    MortgageSimulator simulator;

    // LiveData observables para que la UI reciba actualizaciones automáticas.
    // - payment: almacena el pago calculado.
    // - errorCapital: indica si el capital introducido es inferior al mínimo permitido.
    // - errorDeadline: indica si el plazo (años o meses) es inferior al mínimo permitido.
    MutableLiveData<Double> payment = new MutableLiveData<>();
    MutableLiveData<Double> errorCapital = new MutableLiveData<>();
    MutableLiveData<Integer> errorDeadline = new MutableLiveData<>();
    MutableLiveData<Boolean> calculating= new MutableLiveData<>();


    // es el constructor del ViewModel.
    public MyMortgageViewModel(@NonNull Application application) {
        super(application);
        // Se crea un único hilo en segundo plano donde se ejecutarán los cálculos.
        executor = Executors.newSingleThreadExecutor();
        // Se instancia el simulador que realizará los cálculos.
        simulator = new MortgageSimulator();

    }
    public void calculate (double capital, int deadline){
        // Se construye la solicitud con los datos del usuario.
        final MortgageSimulator.Request request = new MortgageSimulator.Request(capital, deadline);

// Se ejecuta la tarea en un hilo secundario.
        executor.execute(new Runnable() {
            @Override
            public void run() {
                simulator.calculate(request , new MortgageSimulator.Callback() {

                    @Override
                    public void whenPaymentIsCalculated(double resultingPayment) {
                        // Se limpian los posibles errores previos.
                        errorCapital.postValue(null);
                        errorDeadline.postValue(null);
                        // Se publica el resultado del cálculo.
                        payment.postValue(resultingPayment);
                    }
                    @Override
                    // Llamado cuando el capital es menor al mínimo permitido.
                    public void whenErrorCapitalBelowMin(double minimunCapital) {
                        errorCapital.postValue(minimunCapital);
                    }
                    // Llamado cuando el plazo es menor al mínimo permitido.
                    @Override
                    public void whenErrorDeadlineBelowMin(int minimunDeadline) {
                        errorDeadline.postValue(minimunDeadline);
                    }
                    @Override
                    public void onCalculatingStart() {
                        calculating.postValue(true);
                    }

                    @Override
                    public void onCalculatingEnd() {
                        calculating.postValue(false);
                    }
                });
            }
        });
    }
}
