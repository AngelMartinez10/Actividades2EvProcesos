package Actividad10_Ferreteria;

import java.util.*;

public class Actividad {

    private final String nombre;
    private final List<Recurso> recursos;

    public Actividad(String nombre, Recurso... recursos) {
        this.nombre = nombre;
        this.recursos = Arrays.asList(recursos);
        this.recursos.sort(Comparator.comparingInt(Recurso::getId));
    }

    public void ejecutar(String agente) throws InterruptedException {
        bloquearRecursos(0, agente);
    }

    private void bloquearRecursos(int i, String agente) {
        if (i == recursos.size()) {
            int tiempo = 50 + new Random().nextInt(151);
            System.out.println(agente + " ejecutando " + nombre + " (" + tiempo + " ms)");
            try {
                Thread.sleep(tiempo);
            } catch (InterruptedException exception) {
                System.out.println("Excepción de Interrupción");
            }
            return;
        }

        synchronized (recursos.get(i)) {
            bloquearRecursos(i + 1, agente);
        }
    }
}
