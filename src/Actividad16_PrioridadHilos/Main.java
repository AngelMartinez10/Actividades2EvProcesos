package Actividad16_PrioridadHilos;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ArrayList<HiloConVelocidad> hilos = new ArrayList<>();

        // Menor prioridad -> menos tiempo de espera -> incrementa más rápido
        for (int i = 1; i <= 10; i++) {
            long tiempoEspera = (11 - i) * 20;
            hilos.add(new HiloConVelocidad("Hilo-" + i, tiempoEspera));
        }

        // Arrancar todos los hilos
        for (HiloConVelocidad hilo : hilos) {
            hilo.start();
        }

        int duracionSegundos = 5;

        System.out.println("Los hilos corren durante " + duracionSegundos + " segundos.");
        Thread.sleep(duracionSegundos * 1000L);

        // Interrumpir todos los hilos
        for (HiloConVelocidad hilo : hilos) {
            hilo.interrupt();
        }

        // Mostrar contadores
        for (HiloConVelocidad hilo : hilos) {
            System.out.printf("%s -> el contador final es de: %d%n", hilo.getIdHilo(), hilo.getContador());
        }
    }
}

