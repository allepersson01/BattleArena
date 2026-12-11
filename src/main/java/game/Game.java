package game;
import characters.Character;
import server.MatchResult;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Game {
    private final Character player;
    private final Character computer;
    private final ComputerAI computerAI = new ComputerAI();
    private final Scanner scanner = new Scanner(System.in);

    public Game(Character selectedPlayer, Character selectedComputer){
        this.player = selectedPlayer;
        this.computer = selectedComputer;
    }

    public void showStatus(){
        System.out.println("===== BATTLE ARENA =====");
        System.out.println(player.getName() + ": " + player.getHp() + " HP");
        System.out.println(computer.getName() + ": " + computer.getHp() + " HP");
    }

    public void performAction(Character attacker, Character defender, ActionType action){
        if(action == ActionType.ATTACK){
            performAttack(attacker, defender);
        }else if (action == ActionType.SPECIAL){
            attacker.useSpecialAbility();
            System.out.println(attacker.getName() + " uses their special ability!");
        }

    }

    public void performAttack(Character attacker, Character defender){
        int damage = attacker.attack();
        defender.takeDamage(damage);
        System.out.println(attacker.getName() + " attacks "
                + defender.getName() + " for " + damage
                + " damage!");
    }

    public MatchResult play(){
        boolean playerTurn = ThreadLocalRandom.current().nextBoolean();
        int round = 1;

        System.out.println("===== BATTLE ARENA =====");

        if (playerTurn) {
            System.out.println("Player starts!");
        } else {
            System.out.println("Computer starts!");
        }

        while(player.isAlive() && computer.isAlive()){
            System.out.println("===== ROUND " + round + " =====");
            if(playerTurn){
                System.out.println("Your turn:");
                ActionType action = choosePlayerAction();
                performAction(player, computer, action);
            }else{
                System.out.println("Computers turn:");
                ActionType action = computerAI.chooseAction();
                performAction(computer, player, action);
            }
            showStatus();
            playerTurn = !playerTurn;
            round++;
        }
        if(player.isAlive()){
            System.out.println(player.getName() + " Wins!");
        }else{
            System.out.println("Computer Wins!");
        }
        String winner;

        if (player.isAlive()) {
            winner = player.getName();
        } else {
            winner = computer.getName();
        }

        return new MatchResult(
                player.getName(),
                player.getClass().getSimpleName(),
                computer.getClass().getSimpleName(),
                winner,
                round - 1
        );}

    private ActionType choosePlayerAction() {

        while (true) {
            System.out.println("Choose your action:");
            System.out.println("1. ATTACK");
            System.out.println("2. SPECIAL");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    return ActionType.ATTACK;

                case "2":
                    return ActionType.SPECIAL;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
