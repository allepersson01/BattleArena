package client;

import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public void sendResult(String result) {
        try (Socket socket = new Socket(HOST, PORT);
             PrintWriter out = new PrintWriter(
                     socket.getOutputStream(), true)) {

            out.println(result);
            System.out.println("Resultatet skickades till servern!");

        } catch (Exception e) {
            System.out.println("Kunde inte kontakta servern: " + e.getMessage());
        }
    }
}
