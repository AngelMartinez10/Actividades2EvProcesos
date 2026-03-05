package Actividad10_Ferreteria;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class Recurso {

    private static final AtomicInteger contador = new AtomicInteger(0);
    private final int id;

    public Recurso() {
        this.id = contador.getAndIncrement();
    }

    public int getId() {
        return id;
    }

    public abstract String getNombre();
}
