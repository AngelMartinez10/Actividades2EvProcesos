package Actividad6_UDP;

import java.net.*;
import java.util.regex.*;

public class ClienteUDP {

    public static void main(String[] args) throws Exception {

        if (args.length != 3) {
            System.out.println("Uso: java ClienteUDP <servidor> <puerto> <nombreCliente>");
            return;
        }

        String servidor = args[0];
        int puerto = Integer.parseInt(args[1]);
        String nombreCliente = args[2];

        InetAddress dirServidor = InetAddress.getByName(servidor);
        DatagramSocket socket = new DatagramSocket();

        String saludo = "@hola#" + nombreCliente + "@";
        byte[] datos = saludo.getBytes();

        DatagramPacket envio = new DatagramPacket(datos, datos.length, dirServidor, puerto);
        socket.send(envio);

        byte[] buffer = new byte[1024];
        Pattern patron = Pattern.compile("@hola#(.+)@");

        while (true) {
            DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);
            socket.receive(respuesta);

            // VALIDACIÓN DE ORIGEN (IP y Puerto)
            boolean mismaIP = respuesta.getAddress().equals(dirServidor);
            boolean mismoPuerto = respuesta.getPort() == puerto;

            if (!mismaIP || !mismoPuerto) {
                System.out.println("AVISO: Recibido datagrama de origen inesperado: " + respuesta.getAddress() + ":" + respuesta.getPort());
                continue; // Ignoramos este paquete y seguimos esperando
            }

            String mensaje = new String(respuesta.getData(), 0, respuesta.getLength());
            Matcher matcher = patron.matcher(mensaje);

            if (matcher.matches()) {
                String nombreServidor = matcher.group(1);
                System.out.println("Servidor: " + nombreServidor);
                break;
            }
        }
        socket.close();
    }
}
