package Actividad7_ProductorConsumidor;

import java.util.Random;

public class Productor implements Runnable {

    private final BufferCircular buffer;
    private final int totalDatos;
    private final Random rand = new Random();

    public Productor(BufferCircular buffer, int totalDatos) {
        this.buffer = buffer;
        this.totalDatos = totalDatos;
    }

    @Override
    public void run() {

        for (int i = 1; i <= totalDatos; i++) {
            try {
                buffer.producir(i);
                System.out.println("Productor ha producido: " + i);
                Thread.sleep(rand.nextInt(2001)); // Entre 0 y 2000 ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Excepción de Interrupción (Productor)");
            }
        }

    }
}

