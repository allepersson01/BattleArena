import characters.Warrior;
import characters.Archer;
import characters.Mage;
import game.Game;
import client.Client;
import server.MatchResult;
import server.Server;

public class Main {
    public static void main(String[] args) {
        Warrior player = new Warrior("Alle");
        Mage computer = new Mage("Veigar");
        Game game = new Game(player, computer);

        MatchResult result = game.play();

        Client client = new Client();
        client.sendResult(result.toFileString());
    }
}
