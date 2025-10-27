import java.io.*;
import java.net.*;

public class Servidor2 {
    public static void main(String[] args) {
        final int PORT = 5001;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor réplica ativo na porta " + PORT);
            Socket clientSocket = serverSocket.accept();
            System.out.println("Cliente conectado à réplica: " + clientSocket.getInetAddress());

            File file = new File("exemplo_grande.txt");
            try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));
                 OutputStream out = clientSocket.getOutputStream()) {

                byte[] buffer = new byte[1024];
                int bytesRead;
                int count = 0;

                while ((bytesRead = bis.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                    out.flush();
                    count++;
                    System.out.println("[Réplica] Enviando bloco " + count);
                    Thread.sleep(1000);
                }

                System.out.println("[Réplica] Envio concluído com sucesso!");
            }
        } catch (Exception e) {
            System.err.println("Erro no servidor réplica: " + e.getMessage());
        }
    }
}
