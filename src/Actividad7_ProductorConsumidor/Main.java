package Actividad7_ProductorConsumidor;

public class Main {

    public static void main(String[] args) {

        int totalDatos = 30;
        BufferCircular buffer = new BufferCircular(4);

        Thread productor = new Thread(new Productor(buffer, totalDatos));
        Thread consumidor = new Thread(new Consumidor(buffer, totalDatos));

        productor.start();
        consumidor.start();

    }
}
