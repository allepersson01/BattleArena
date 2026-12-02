import characters.Warrior;
import characters.Archer;
import characters.Mage;
import game.Game;

public class Main {
    public static void main(String[] args) {
        Warrior player = new Warrior("Alle");
        Mage computer = new Mage("Veigar");
        Game game = new Game(player, computer);

        game.play();
    }
}
