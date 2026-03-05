package Actividad16_PrioridadHilos;

class HiloConVelocidad extends Thread {

    private final String id;
    private final long tiempoEspera; // ms
    private long contador = 0;

    public HiloConVelocidad(String id, long tiempoEspera) {
        this.id = id;
        this.tiempoEspera = tiempoEspera;
    }

    public long getContador() {
        return contador;
    }

    @Override
    public void run() {

        try {
            while (!Thread.currentThread().isInterrupted()) {
                contador++;
                Thread.sleep(tiempoEspera); // menor prioridad = menos tiempo de espera
            }
        } catch (InterruptedException e) {
            // Se interrumpen, por lo tanto, no pongo texto porque sino saldrá por pantalla
        }

    }

    public String getIdHilo() {
        return id;
    }

}
