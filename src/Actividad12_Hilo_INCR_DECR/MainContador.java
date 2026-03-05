package Actividad12_Hilo_INCR_DECR;

public class MainContador {

    public static void main(String[] args) {

        Contador contador = new Contador(0, 5); // máximo = 5

        for (int i = 0; i < 3; i++) {
            new Thread(new HiloIncr("INC" + i, contador)).start();
            new Thread(new HiloDecr("DEC" + i, contador)).start();
        }
    }
}
