package Actividad12_Hilo_INCR_DECR;

public class Contador {

    private int cuenta;
    private final int max;

    Contador(int valorInicial, int max) {
        this.cuenta = valorInicial;
        this.max = max;
    }

    public synchronized int getCuenta() {
        return cuenta;
    }

    public synchronized void incrementa() throws InterruptedException {
        while (cuenta == max) {
            wait();
        }
        cuenta++;
        notifyAll();
    }

    public synchronized void decrementa() throws InterruptedException {
        while (cuenta == 0) {
            wait();
        }
        cuenta--;
        notifyAll();
    }
}
