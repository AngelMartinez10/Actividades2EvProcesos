package ActividadRcat_TCP;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClienteTCP {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: java ClienteTCP <ip> <puerto>");
            return;
        }

        String ip = args[0];
        int puerto = Integer.parseInt(args[1]);

        try (
                Socket socket = new Socket(ip, puerto);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Conectado al servidor");

            while (true) {
                System.out.print("> ");
                String comando = scanner.nextLine();

                out.write(comando);
                out.newLine();
                out.flush();

                if (comando.startsWith("@rcat#")) {
                    manejarRespuestaRcat(in);
                } else if (comando.startsWith("@exit#")) {
                    System.out.println(in.readLine());
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void manejarRespuestaRcat(BufferedReader in) throws IOException {
        String linea = in.readLine();

        if (!linea.startsWith("@rcat_reply_start#")) {
            return;
        }

        int errorCode = Integer.parseInt(linea.replaceAll("[^0-9]", ""));

        if (errorCode != 0) {
            System.out.println("Error al acceder al archivo");
            return;
        }

        while (!(linea = in.readLine()).equals("@rcat_reply_end#@")) {
            System.out.println(linea);
        }
    }
}
