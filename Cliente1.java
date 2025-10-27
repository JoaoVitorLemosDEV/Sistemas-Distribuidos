import java.io.*;
import java.net.*;

public class Cliente1 {
    public static void main(String[] args) {
        String arquivoSaida = "saida.txt";

        try {
            baixarArquivo("127.0.0.1", 5000, arquivoSaida); // Servidor principal
            System.out.println("Download finalizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Falha detectada no servidor principal: " + e.getMessage());
            System.out.println("Tentando servidor réplica...");
            try {
                baixarArquivo("127.0.0.1", 5001, arquivoSaida); // Servidor réplica
                System.out.println("Download finalizado com sucesso!");
            } catch (Exception ex) {
                System.out.println("Erro ao conectar à réplica: " + ex.getMessage());
            }
        }
    }

    static void baixarArquivo(String host, int port, String arquivoSaida) throws IOException {
        try (Socket socket = new Socket(host, port);
             InputStream in = socket.getInputStream();
             FileOutputStream fos = new FileOutputStream(arquivoSaida, true)) {

            System.out.println("Conectado a " + host + ":" + port);

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                System.out.println("Recebendo dados...");
            }

            System.out.println("Download concluído de " + host + ":" + port);
        }
    }
}
