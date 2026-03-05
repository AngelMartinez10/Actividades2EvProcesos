package Actividad7_ProductorConsumidor;

import java.util.Random;

public class Consumidor implements Runnable {

    private final BufferCircular buffer;
    private final int totalDatos;
    private final Random rand = new Random();

    public Consumidor(BufferCircular buffer, int totalDatos) {
        this.buffer = buffer;
        this.totalDatos = totalDatos;
    }

    @Override
    public void run() {

        for (int i = 1; i <= totalDatos; i++) {
            try {
                int dato = buffer.consumir();
                Thread.sleep(rand.nextInt(2001)); // Entre 0 y 2000 ms
                System.out.println("Consumidor ha consumido: " + dato);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Excepción de Interrupción (Consumidor)");
            }
        }

    }
}

