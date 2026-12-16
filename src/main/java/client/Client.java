package client;

import server.MatchResult;
import server.Server;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class Client {
    private static final int TIMEOUT = 5000;

    public boolean sendResult(MatchResult result) {
        return request("SAVE", result);
    }

    public void showMatchHistory() {
        request("HISTORY", null);
    }

    private boolean request(String command, MatchResult result) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("127.0.0.1", Server.PORT), TIMEOUT);
            socket.setSoTimeout(TIMEOUT);

            try (DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                 DataInputStream in = new DataInputStream(socket.getInputStream())) {
                out.writeUTF(command);
                if (result != null) {
                    out.writeUTF(result.toFileString());
                }
                out.flush();

                String response = in.readUTF();
                if (!response.equals("OK")) {
                    System.out.println("Serverfel: " + response);
                    return false;
                }

                if (result != null) {
                    System.out.println("Resultatet har sparats!");
                } else {
                    printHistory(in);
                }
                return true;
            }
        } catch (IOException e) {
            System.out.println("Kunde inte kommunicera med servern. Kontrollera att den är igång. " + e);
            return false;
        }
    }

    private void printHistory(DataInputStream in) throws IOException {
        int count = in.readInt();
        System.out.println("\n--- Matchhistorik ---");
        if (count == 0) {
            System.out.println("Det finns ingen matchhistorik ännu.");
        }
        for (int i = 0; i < count; i++) {
            System.out.println(in.readUTF());
        }
    }
}
