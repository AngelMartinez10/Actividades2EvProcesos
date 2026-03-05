package ActividadRcatMultihilo_HiloServidor;

import java.io.*;
import java.net.Socket;

public class RcatHiloServidor implements Runnable {

    private final Socket cliente;

    public RcatHiloServidor(Socket cliente) {
        this.cliente = cliente;
    }

    @Override
    public void run() {

        try (
                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)
        ) {

            String peticion;

            while ((peticion = entrada.readLine()) != null) {

                // Cerrar conexión
                if (peticion.equals("@exit#@")) {
                    salida.println("@exit_reply#@");
                    break;
                }

                // Comando rcat
                if (peticion.startsWith("@rcat#") && peticion.endsWith("@")) {

                    String rutaArchivo = peticion.substring(6, peticion.length() - 1);
                    File fichero = new File(rutaArchivo);

                    if (!fichero.exists() || !fichero.canRead()) {
                        salida.println("@rcat_reply_start#1@");
                        salida.println("@rcat_reply_end#@");
                        continue;
                    }

                    salida.println("@rcat_reply_start#0@");

                    try (BufferedReader lector = new BufferedReader(new FileReader(fichero))) {
                        String linea;
                        while ((linea = lector.readLine()) != null) {
                            salida.println(linea);
                        }
                    }

                    salida.println("@rcat_reply_end#@");
                }
            }

        } catch (IOException e) {
            System.out.println("Conexión interrumpida con cliente.");
        } finally {
            try {
                cliente.close();
                System.out.println("Cliente finalizado.");
            } catch (IOException e) {
                System.out.println("Error cerrando conexión.");
            }
        }
    }
}