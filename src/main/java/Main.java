import characters.Warrior;
import characters.Archer;
import characters.Mage;
import game.Game;
import client.Client;
import server.Server;
import server.MatchResult;

public class Main {
    public static void main(String[] args) {
        Warrior player = new Warrior("Alle");
        Mage computer = new Mage("Veigar");
        Game game = new Game(player, computer);

        Server server = new Server();
        Client client = new Client(server);

        MatchResult result = game.play();

        client.sendResult(result);
        client.showMatchHistory();
    }
}
