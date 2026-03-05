package Actividad13_Puente;

import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Puente puente = new Puente();
        Random r = new Random();
        int idPersona = 1;

        int tMinLlegada = 1;
        int tMaxLlegada = 5;
        int tMinPaso = 3;
        int tMaxPaso = 10;
        int minPeso = 40;
        int maxPeso = 120;

        String[] sentidos = {"NORTE", "SUR"};

        while (true) {

            int peso = minPeso + r.nextInt(maxPeso - minPeso + 1);
            String sentido = sentidos[r.nextInt(2)];

            Persona p = new Persona("P" + idPersona++, puente, sentido, peso, tMinPaso, tMaxPaso);
            new Thread(p).start();

            int llegada = tMinLlegada + r.nextInt(tMaxLlegada - tMinLlegada + 1);

            try {
                Thread.sleep(llegada * 100L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Expeción de Interrupción (Main)");
            }

        }
    }
}
