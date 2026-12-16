package server;

public class MatchResult {

    private final String playerName;
    private final String playerCharacter;
    private final String computerCharacter;
    private final String winner;
    private final int rounds;

    public MatchResult(String playerName, String playerCharacter,
                       String computerCharacter, String winner, int rounds) {
        this.playerName = playerName;
        this.playerCharacter = playerCharacter;
        this.computerCharacter = computerCharacter;
        this.winner = winner;
        this.rounds = rounds;
    }

    public String toFileString() {
        return playerName + ";" + playerCharacter + ";" +
                computerCharacter + ";" + winner + ";" + rounds;
    }

    public String getWinner() {
        return winner;
    }

    public int getRounds() {
        return rounds;
    }
}