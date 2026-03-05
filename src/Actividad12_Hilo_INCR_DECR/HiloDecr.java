package Actividad12_Hilo_INCR_DECR;

public class HiloDecr implements Runnable {

    private final String id;
    private final Contador cont;

    HiloDecr(String id, Contador c) {
        this.id = id;
        this.cont = c;
    }

    @Override
    public void run() {
        while (true) {
            try {
                cont.decrementa();
                System.out.println("Hilo " + id + " decrementa -> " + cont.getCuenta());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Excepción de Interrupción (descr)");
            }
        }
    }
}
