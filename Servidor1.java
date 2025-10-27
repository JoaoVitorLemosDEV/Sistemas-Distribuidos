import java.io.*;
import java.net.*;

public class Servidor1 {
    public static void main(String[] args) {
        final int PORT = 5000;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor 1 ativo na porta " + PORT);
            Socket clientSocket = serverSocket.accept();
            System.out.println("Cliente conectado: " + clientSocket.getInetAddress());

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
                    System.out.println("Enviando bloco " + count);

                    if (count == 5) {
                        System.out.println("Simulando falha no servidor 1...");
                        System.exit(0);
                    }

                    Thread.sleep(1000);
                }

                System.out.println("Envio concluído com sucesso!");
            }
        } catch (Exception e) {
            System.err.println("Erro no servidor 1: " + e.getMessage());
        }
    }
}
