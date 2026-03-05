package Actividad10_Ferreteria;

public class Main {
    public static void main(String[] args) {

        Taladro taladro = new Taladro();
        Destornillador destornillador = new Destornillador();
        Alicates alicates = new Alicates();

        Actividad A1 = new Actividad("A1", destornillador, taladro);
        Actividad A2 = new Actividad("A2", destornillador, alicates);
        Actividad A3 = new Actividad("A3", taladro, destornillador, alicates);

        new Agente("Agente-A1-1", A1).start();
        new Agente("Agente-A1-2", A1).start();
        new Agente("Agente-A2", A2).start();
        new Agente("Agente-A3", A3).start();
    }
}
