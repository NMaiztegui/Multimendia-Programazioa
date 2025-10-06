package eus.naroamaiztegui.mvvm;

public class MortgageSimulator {
    // Clase interna que representa los datos de entrada necesarios para realizar el cálculo.
    public static class Request {
        public double capital;
        public int deadline;

       //constructor
        public Request (double capital, int deadline) {
            this.capital = capital;
            this.deadline= deadline;
        }
    }
    /**
     * Interfaz de devolución de resultados (Callback).
     * Permite comunicar los resultados del cálculo o posibles errores
     * al código que llamó a MortgageSimulator (normalmente el ViewModel).
     */
    interface Callback {
        //Llamado cuando el cálculo del pago mensual se realiza correctamente.
        void whenPaymentIsCalculated(double payment);
        //Llamado cuando el capital introducido es inferior al mínimo permitido.
        void whenErrorCapitalBelowMin(double minimunCapital);
        //Llamado cuando el plazo introducido es inferior al mínimo permitido.
        void whenErrorDeadlineBelowMin(int minimunDeadline);
        void onCalculatingStart();
        void onCalculatingEnd();
    }

    //metodo principal que calcula la hipoteca
    public void calculate(Request request, Callback callback) {
        callback.onCalculatingStart();
        double interest = 0;
        double minimunCapital = 0;
        int minimunDeadline= 0;
        try {
            Thread.sleep(2500);  // long run operation
            interest = 0.01605;
            minimunCapital = 1000;
            minimunDeadline = 2;
        } catch (InterruptedException e) {}

        boolean error = false;
        if (request.capital < minimunCapital) {
            callback.whenErrorCapitalBelowMin(minimunCapital);
            error = true;
        }

        if (request.deadline < minimunDeadline) {
            callback.whenErrorDeadlineBelowMin(minimunDeadline);
            error = true;
        }
        //si no hubo error se calcula
        if(!error) {
            callback.whenPaymentIsCalculated(request.capital * interest / 12 / (1 - Math.pow(1 + (interest / 12), -request.deadline* 12)));
        }
        callback.onCalculatingEnd();

    }
}
