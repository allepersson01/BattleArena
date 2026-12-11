import characters.Warrior;
import characters.Archer;
import characters.Mage;
import game.Game;
import client.Client;
import server.Server;
import server.MatchResult;
import java.util.Scanner;
import java.util.Random;
import characters.Character;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Battle Arena!");
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();
        System.out.println("Choose your character:");
        System.out.println("1. Warrior");
        System.out.println("2. Mage");
        System.out.println("3. Archer");

        int choice = scanner.nextInt();
        scanner.nextLine();

        Character player;

        switch (choice) {
            case 1 -> player = new Warrior(playerName);
            case 2 -> player = new Mage(playerName);
            case 3 -> player = new Archer(playerName);
            default -> {
                System.out.println("Invalid choice. Warrior selected.");
                player = new Warrior(playerName);
            }
        }
        Random random = new Random();
        int computerChoice = random.nextInt(3) + 1;

        Character computer;

        switch (computerChoice) {
            case 1 -> computer = new Warrior("Veigar");
            case 2 -> computer = new Mage("Veigar");
            default -> computer = new Archer("Veigar");
        }
        Game game = new Game(player, computer);

        Server server = new Server();
        Client client = new Client(server);

        MatchResult result = game.play();

        client.sendResult(result);
        client.showMatchHistory();
    }
}
