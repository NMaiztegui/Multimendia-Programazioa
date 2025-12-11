package eus.naroamaiztegui.livedata;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

import static java.util.concurrent.TimeUnit.SECONDS;

import androidx.lifecycle.LiveData;

public class Trainer {
    // Interfaz para recibir los comandos generados por el entrenador.
    interface TrainerListener{
        void onCommand (String command);
    }
    // Generador de números aleatorios para elegir ejercicios y repeticiones.
    Random random = new Random();
    // Scheduler con un hilo para ejecutar tareas periódicas en segundo plano.
    ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    // Referencia a la tarea programada para poder cancelarla después.
    ScheduledFuture<?> training;

    void beginTraining(TrainerListener trainerListener) {


        if (training == null || training.isCancelled()) {
            training = scheduler.scheduleWithFixedDelay(new Runnable() {
                int exercise;
                int repetitions = -1;

                @Override
                public void run() {
                    // Si repetitions < 0 significa que hay que iniciar un nuevo bloque:
                    // elegimos repeticiones aleatorias entre 3 y 5 y un ejercicio entre 1 y 5.
                    if (repetitions < 0) {
                        repetitions = random.nextInt(3) + 3;
                        exercise = random.nextInt(5) + 1;
                    }
                    // 1) El runnable genera la cadena y la envía al listener:
                    trainerListener.onCommand("EXERCISE" + exercise + ":" + (repetitions == 0 ? "CHANGE" : repetitions));
                    repetitions--;
                }
            }, 0, 1, SECONDS);
        }

    }
        
        void stopTraining(){
            if (training!=null ){
                training.cancel(true);
            }
        }


        LiveData<String> commandLiveData = new LiveData<String>(){
            @Override
            protected void onActive(){
                super.onActive();

                // 2) En onActive se crea el listener; su parametro 'command' recibe esa cadena:
                beginTraining(new TrainerListener(){
                    @Override
                    public void onCommand(String command){
                        postValue(command); // se publica exactamente la misma cadena en el LiveData
                    }
                });
            }

            @Override
            protected void onInactive(){
                super.onInactive();
                stopTraining();
            }
        };


}

