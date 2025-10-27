import java.io.*;
import java.net.*;

public class ClienteCopia {
    public static void main(String[] args) {
        String arquivoSaida = "saida.txt";

        try {
            baixarArquivo("127.0.0.1", 5000, arquivoSaida); // Servidor principal
        } catch (Exception e) {
            try {
                baixarArquivo("127.0.0.1", 5001, arquivoSaida); // Servidor réplica
            } catch (Exception ex) {
                System.out.println("Erro ao conectar à réplica: " + ex.getMessage());
            }
        }

        System.out.println("Download finalizado com sucesso!");
    }

    static void baixarArquivo(String host, int port, String arquivoSaida) throws IOException {
        try (Socket socket = new Socket(host, port);
             InputStream in = socket.getInputStream();
             FileOutputStream fos = new FileOutputStream(arquivoSaida, true)) {


            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                System.out.println("Recebendo dados...");
            }
        }
    }
}
