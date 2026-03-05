package Actividad6_UDP;

import java.net.*;
import java.util.regex.*;

public class ServidorUDP {

    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.out.println("Uso: java ServidorUDP <puerto> <nombreServidor>");
            return;
        }

        int puerto = Integer.parseInt(args[0]);
        String nombreServidor = args[1];

        DatagramSocket socket = new DatagramSocket(puerto);
        byte[] buffer = new byte[1024];

        Pattern patron = Pattern.compile("@hola#(.+)@");

        System.out.println("Servidor '" + nombreServidor + "' escuchando en puerto " + puerto);

        while (true) {
            DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
            socket.receive(paquete);

            String mensaje = new String(paquete.getData(), 0, paquete.getLength());
            Matcher matcher = patron.matcher(mensaje);

            if (matcher.matches()) {
                String nombreCliente = matcher.group(1);
                System.out.println("Presentación recibida de: " + nombreCliente);

                String respuesta = "@hola#" + nombreServidor + "@";
                byte[] datosRespuesta = respuesta.getBytes();

                DatagramPacket respuestaPaquete = new DatagramPacket(datosRespuesta, datosRespuesta.length, paquete.getAddress(), paquete.getPort());

                socket.send(respuestaPaquete);
            } else {
                // FORMATO INCORRECTO
                System.out.println("AVISO: Formato de mensaje no válido de " + paquete.getAddress() + ":" + paquete.getPort() + " -> " + mensaje);
            }
        }
    }
}
