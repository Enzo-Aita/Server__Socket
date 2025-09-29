package principal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Digite a porta do servidor: ");
            int porta = sc.nextInt();

            ServerSocket servidor = new ServerSocket(porta);
            System.out.println("Servidor aguardando conexão na porta " + porta + "...");

            Socket socket = servidor.accept(); // espera cliente
            System.out.println("Cliente conectado: " + socket.getInetAddress().getHostAddress());

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String mensagem;
            while ((mensagem = in.readLine()) != null) {
                System.out.println("Cliente: " + mensagem);
            }

            servidor.close();
        } catch (IOException e) {
            System.err.println("Problemas de IO: " + e.getMessage());
        }
    }
}
