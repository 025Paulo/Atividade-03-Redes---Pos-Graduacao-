// @author Paulo Batista

import java.io.*;
import java.net.*;

public class Servidor {

    public static void main(String[] args) {
        System.out.println("Servidor aguardando conexão na porta 50000...");

        try (ServerSocket serverSocket = new ServerSocket(50000)) {

            Socket socket = serverSocket.accept();
            System.out.println("Cliente conectado: " + socket.getInetAddress());

            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            Pessoa pessoa = (Pessoa) ois.readObject();

            System.out.println("Dados recebidos:");
            System.out.println("Nome: " + pessoa.getNome());
            System.out.println("Idade: " + pessoa.getIdade());

            out.println("Dados recebidos corretamente!");

            ois.close();
            out.close();
            socket.close();

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}