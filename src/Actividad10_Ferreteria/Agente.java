package Actividad10_Ferreteria;

public class Agente extends Thread {

    private final Actividad actividad;

    public Agente(String nombre, Actividad actividad) {
        super(nombre);
        this.actividad = actividad;
    }

    @Override
    public void run() {

        try {
            while (true) {
                actividad.ejecutar(getName());
            }
        } catch (InterruptedException e) {
            interrupt();
        }

    }
}
