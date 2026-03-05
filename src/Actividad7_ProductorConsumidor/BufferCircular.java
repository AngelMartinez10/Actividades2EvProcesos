package Actividad7_ProductorConsumidor;

public class BufferCircular {

    private final int[] buffer;
    private int capacidad;
    private int count = 0;
    private int in = 0;
    private int out = 0;

    public BufferCircular(int capacidad) {
        this.capacidad = capacidad;
        this.buffer = new int[capacidad];
    }

    public synchronized void producir(int dato) {

        while (count == capacidad) { // buffer lleno
            try {
                wait();
            } catch (InterruptedException exception) {
                System.out.println("Excepción de Interrupción (producir)");
            }
        }

        buffer[in] = dato;
        in = (in + 1) % capacidad;
        count++;
        notifyAll();

    }

    public synchronized int consumir() {

        while (count == 0) { // buffer vacío
            try {
                wait();
            } catch (InterruptedException exception) {
                System.out.println("Excepción de Interrupción (consumir)");
            }
        }

        int dato = buffer[out];
        out = (out + 1) % capacidad;
        count--;
        notifyAll();
        return dato;

    }
}
