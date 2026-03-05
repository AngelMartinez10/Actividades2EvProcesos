package Actividad13_Puente;

public class Puente {

    private int personasNorte = 0;
    private int personasSur = 0;
    private int peso = 0;

    private static final int MAX_PESO = 200;
    private static final int MAX_PERSONAS_PUENTE = 4;
    private static final int MAX_PERSONAS_SENTIDO = 3;

    private String direccionActual = null;

    public synchronized boolean autorizacionPaso(String sentido, int pesoPersona) {

        while (true) {

            // Verificar que no se supera el peso
            if (peso + pesoPersona > MAX_PESO) return false;

            // Verificar el máximo por sentido
            if ("NORTE".equals(sentido)) {
                if (personasNorte >= MAX_PERSONAS_SENTIDO) return false;
            } else {
                if (personasSur >= MAX_PERSONAS_SENTIDO) return false;
            }

            // Verificar el máximo total
            int total = personasNorte + personasSur;
            if (total >= MAX_PERSONAS_PUENTE) return false;

            // Verificar el sentido
            if (direccionActual == null || direccionActual.equals(sentido)) {
                direccionActual = sentido;
                if ("NORTE".equals(sentido)) personasNorte++;
                else personasSur++;
                peso += pesoPersona;
                return true;
            } else {
                return false; // otro sentido está cruzando
            }
        }
    }

    public synchronized void terminaPaso(String sentido, int pesoPersona) {

        if ("NORTE".equals(sentido)) personasNorte--;
        else personasSur--;
        peso -= pesoPersona;

        // Si el puente está vacío, se puede cambiar de dirección
        if (personasNorte + personasSur == 0) {
            direccionActual = null;
        }

        notifyAll();
    }

    public synchronized int getPeso() {
        return peso;
    }
    public synchronized int getTotalPersonas() {
        return personasNorte + personasSur;
    }
    public synchronized int getPersonasNorte() {
        return personasNorte;
    }
    public synchronized int getPersonasSur() {
        return personasSur;
    }
}
