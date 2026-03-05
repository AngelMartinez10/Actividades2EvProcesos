package ActividadRcatMultihilo_HiloServidor;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class RcatCliente {

    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Uso: java ClienteRcatApp <ip> <puerto>");
            return;
        }

        String direccion = args[0];
        int puerto = Integer.parseInt(args[1]);

        try (
                Socket conexion = new Socket(direccion, puerto);
                BufferedReader entradaServidor = new BufferedReader(
                        new InputStreamReader(conexion.getInputStream(), "UTF-8"));
                PrintWriter salidaServidor = new PrintWriter(
                        new OutputStreamWriter(conexion.getOutputStream(), "UTF-8"), true);
                Scanner teclado = new Scanner(System.in)
        ) {

            while (true) {

                System.out.print("Introduce comando: ");
                String comando = teclado.nextLine();

                // Salir
                if (comando.equalsIgnoreCase("exit") || comando.equals("@exit#@")) {
                    salidaServidor.println("@exit#@");
                    String respuesta = entradaServidor.readLine();
                    System.out.println(respuesta);
                    break;
                }

                salidaServidor.println(comando);

                String primeraLinea = entradaServidor.readLine();

                if (primeraLinea == null) {
                    System.out.println("Servidor desconectado.");
                    break;
                }

                // Inicio envío archivo correcto
                if (primeraLinea.startsWith("@rcat_reply_start#0@")) {

                    String lineaArchivo;
                    while (!(lineaArchivo = entradaServidor.readLine()).equals("@rcat_reply_end#@")) {
                        System.out.println(lineaArchivo);
                    }

                }
                // Error lectura archivo
                else if (primeraLinea.startsWith("@rcat_reply_start#1@")) {

                    System.err.println("No se pudo acceder al archivo.");

                    String fin;
                    while (!(fin = entradaServidor.readLine()).equals("@rcat_reply_end#@")) {
                        // simplemente vaciamos
                    }

                } else {
                    System.out.println("Servidor: " + primeraLinea);
                }
            }

        } catch (Exception e) {
            System.out.println("Error en cliente: " + e.getMessage());
        }
    }
}