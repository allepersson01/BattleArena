package server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Server {

    private static final int PORT = 5000;
    private static final Path HISTORY_FILE =
            Path.of("matchhistorik.txt");

    public static void main(String[] args) {
        System.out.println("Server startar...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servern lyssnar på port " + PORT);
            if (Files.exists(HISTORY_FILE)) {
                System.out.println("Tidigare matchresultat:");

                for (String line : Files.readAllLines(HISTORY_FILE)) {
                    System.out.println(line);
                }
            }

            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(clientSocket.getInputStream()))) {

                    String result = in.readLine();

                    if (result != null) {
                        Files.writeString(
                                HISTORY_FILE,
                                result + System.lineSeparator(),
                                StandardOpenOption.CREATE,
                                StandardOpenOption.APPEND
                        );

                        System.out.println("Matchresultat sparat!");
                    }

                } catch (IOException e) {
                    System.out.println("Fel vid mottagning: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Serverfel: " + e.getMessage());
        }
    }
}
