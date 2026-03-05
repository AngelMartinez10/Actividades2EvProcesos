package ActividadRcat_TCP;

import java.io.*;
import java.net.*;
import java.util.regex.*;

public class ServidorTCP {

    private static final Pattern COMMAND_PATTERN =
            Pattern.compile("@([a-zA-Z_]+)#(.*)@");

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Uso: java ServidorTCP <puerto>");
            return;
        }

        int puerto = Integer.parseInt(args[0]);

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            System.out.println("Servidor escuchando en el puerto " + puerto);

            while (true) {
                Socket cliente = serverSocket.accept();
                System.out.println("Cliente conectado");

                manejarCliente(cliente);
                System.out.println("Cliente desconectado");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void manejarCliente(Socket cliente) {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                BufferedWriter out = new BufferedWriter(new OutputStreamWriter(cliente.getOutputStream()))
        ) {
            String linea;

            while ((linea = in.readLine()) != null) {
                Matcher matcher = COMMAND_PATTERN.matcher(linea);

                if (!matcher.matches()) {
                    continue;
                }

                String comando = matcher.group(1);
                String argumento = matcher.group(2);

                if (comando.equals("rcat")) {
                    procesarRcat(argumento, out);
                } else if (comando.equals("exit")) {
                    out.write("@exit_reply#@");
                    out.newLine();
                    out.flush();
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void procesarRcat(String ruta, BufferedWriter out) throws IOException {
        File archivo = new File(ruta);

        if (!archivo.exists() || !archivo.canRead()) {
            out.write("@rcat_reply_start#1@");
            out.newLine();
            out.flush();
            return;
        }

        out.write("@rcat_reply_start#0@");
        out.newLine();

        try (BufferedReader fileReader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = fileReader.readLine()) != null) {
                out.write(linea);
                out.newLine();
            }
        }

        out.write("@rcat_reply_end#@");
        out.newLine();
        out.flush();
    }
}
