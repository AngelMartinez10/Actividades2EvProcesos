package Actividad2_IP_InfoRed;

import java.net.*;
import java.util.Enumeration;

public class InfoRed {

    public static void main(String[] args) throws SocketException {

        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();

        while (interfaces.hasMoreElements()) {

            NetworkInterface ni = interfaces.nextElement();

            System.out.println("---------------------------");
            System.out.println("Interfaz: " + ni.getName());
            System.out.println("Nombre visible: " + ni.getDisplayName());
            System.out.println("Activa: " + ni.isUp());
            System.out.println("Loopback: " + ni.isLoopback());

            for (InterfaceAddress ia : ni.getInterfaceAddresses()) {
                InetAddress addr = ia.getAddress();

                if (addr instanceof Inet4Address) {
                    System.out.println("  IPv4:");
                    System.out.println("    Dirección: " + addr.getHostAddress());
                    System.out.println("    Máscara: /" + ia.getNetworkPrefixLength());

                    InetAddress broadcast = ia.getBroadcast();
                    if (broadcast != null) {
                        System.out.println("    Broadcast: " + broadcast.getHostAddress());
                    }

                } else if (addr instanceof Inet6Address) {
                    System.out.println("  IPv6:");
                    System.out.println("    Dirección: " + addr.getHostAddress());
                    System.out.println("    Prefijo: /" + ia.getNetworkPrefixLength());
                }
            }
        }
    }
}
