package server;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Server {
    public static final int PORT = 5050;
    private final Path historyFile = Path.of("matchhistorik.txt");

    public static void main(String[] args) {
        new Server().start();
    }

    private void start() {
        try (ServerSocket server = new ServerSocket(PORT, 50, InetAddress.getByName("127.0.0.1"))) {
            System.out.println("Servern lyssnar på port " + PORT);
            while (true) {
                Socket client = server.accept();
                Thread.startVirtualThread(() -> handleClient(client));
            }
        } catch (IOException e) {
            System.err.println("Serverfel: " + e.getMessage());
        }
    }

    private void handleClient(Socket client) {
        try (client;
             DataInputStream in = new DataInputStream(client.getInputStream());
             DataOutputStream out = new DataOutputStream(client.getOutputStream())) {
            client.setSoTimeout(5000);
            switch (in.readUTF()) {
                case "SAVE" -> {
                    String result = in.readUTF();
                    if (!MatchResult.isValidLine(result)) {
                        out.writeUTF("Ogiltigt matchresultat.");
                        return;
                    }
                    try {
                        saveResult(result);
                    } catch (IOException e) {
                        System.err.println(e);
                        out.writeUTF("Kunde inte spara resultatet.");
                        return;
                    }
                    out.writeUTF("OK");
                }
                case "HISTORY" -> {
                    List<String> history;
                    try {
                        history = readHistory();
                    } catch (IOException e) {
                        System.err.println(e);
                        out.writeUTF("Kunde inte läsa historiken.");
                        return;
                    }
                    out.writeUTF("OK");
                    out.writeInt(history.size());
                    for (String line : history) {
                        out.writeUTF(line);
                    }
                }
                default -> out.writeUTF("Okänt kommando.");
            }
        } catch (IOException e) {
            System.err.println("Fel vid klientanslutning: " + e);
        }
    }

    // Samma lås för läsning och skrivning. Nätverkstrafiken sker utanför låset.
    private synchronized void saveResult(String result) throws IOException {
        Files.writeString(historyFile, result + System.lineSeparator(),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    private synchronized List<String> readHistory() throws IOException {
        try {
            return Files.readAllLines(historyFile);
        } catch (NoSuchFileException e) {
            return List.of();
        }
    }
}
