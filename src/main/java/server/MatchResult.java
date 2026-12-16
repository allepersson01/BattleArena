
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
        return clean(playerName) + ";" + playerCharacter + ";" +
                computerCharacter + ";" + clean(winner) + ";" + rounds;
    }

    private static String clean(String name) {
        return name.replace(';', ',').replace('\r', ' ').replace('\n', ' ');
    }

    static boolean isValidLine(String line) {
        String[] fields = line.split(";", -1);
        if (fields.length != 5 || line.contains("\n") || line.contains("\r")) {
            return false;
        }
        try {
            return Integer.parseInt(fields[4]) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public String getWinner() {
        return winner;
    }
    public int getRounds() {
        return rounds;
    }
}
