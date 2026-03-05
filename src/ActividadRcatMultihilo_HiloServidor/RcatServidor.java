package ActividadRcatMultihilo_HiloServidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class RcatServidor {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Uso: java RcatServidor <puerto>");
            return;
        }

        int puerto = Integer.parseInt(args[0]);

        try (ServerSocket servidor = new ServerSocket(puerto)) {

            System.out.println("Servidor RCAT activo en puerto " + puerto);

            while (true) {

                Socket nuevoCliente = servidor.accept();

                System.out.println("Nueva conexión desde "
                        + nuevoCliente.getInetAddress().getHostAddress()
                        + ":" + nuevoCliente.getPort());

                Thread hilo = new Thread(new RcatHiloServidor(nuevoCliente));
                hilo.start();
            }

        } catch (IOException e) {
            System.out.println("Error crítico en servidor.");
        }
    }
}