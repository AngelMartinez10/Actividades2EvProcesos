package Actividad13_Puente;

import java.util.Random;

public class Persona implements Runnable {

    private final String id;
    private final int peso;
    private final int tMinPaso, tMaxPaso;
    private final String sentido;
    private final Puente puente;

    public Persona(String id, Puente puente, String sentido, int peso, int tMinPaso, int tMaxPaso) {
        this.id = id;
        this.puente = puente;
        this.sentido = sentido;
        this.peso = peso;
        this.tMinPaso = tMinPaso;
        this.tMaxPaso = tMaxPaso;
    }

    @Override
    public void run() {

        boolean autorizado = false;
        Random r = new Random();

        while (!autorizado) {
            synchronized (puente) {
                autorizado = puente.autorizacionPaso(sentido, peso);
                if (!autorizado) {
                    try {
                        puente.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("Excepción de Interrupción (autorización)");
                    }
                }
            }
        }

        System.out.printf("%s (%d kg) cruza sentido %s, total puente: %d, norte: %d, sur: %d%n", id, peso, sentido, puente.getTotalPersonas(), puente.getPersonasNorte(), puente.getPersonasSur());

        int tiempoPaso = tMinPaso + r.nextInt(tMaxPaso - tMinPaso + 1);

        try {
            Thread.sleep(tiempoPaso * 100L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Excepción de Interrupción (tiempoPaso)");
        }

        synchronized (puente) {

            puente.terminaPaso(sentido, peso);
            System.out.printf("%s ha salido del puente, total puente: %d%n", id, puente.getTotalPersonas());
            puente.notifyAll();

        }
    }
}
