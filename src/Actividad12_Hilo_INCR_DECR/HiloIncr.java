package Actividad12_Hilo_INCR_DECR;

public class HiloIncr implements Runnable {

    private final String id;
    private final Contador cont;

    HiloIncr(String id, Contador c) {
        this.id = id;
        this.cont = c;
    }

    @Override
    public void run() {
        while (true) {
            try {
                cont.incrementa();
                System.out.println("Hilo " + id + " incrementa -> " + cont.getCuenta());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Excepción de Interrupción (incr)");
            }
        }
    }
}
