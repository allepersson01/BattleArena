package client;

import server.MatchResult;
import server.Server;

public class Client {

    private final Server server;

    public Client(Server server) {
        this.server = server;
    }

    public void sendResult(MatchResult result) {
        server.saveResult(result);
    }

    public void showMatchHistory() {
        server.showHistory();
    }
}
