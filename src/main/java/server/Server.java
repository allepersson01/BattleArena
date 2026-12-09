
package server;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Server {

    private final Path historyFile = Path.of("matchhistorik.txt");

    public void saveResult(MatchResult result) {
        try {
            Files.writeString(
                    historyFile,
                    result.toFileString() + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

            System.out.println("Resultatet har sparats!");

        } catch (IOException e) {
            System.out.println("Kunde inte spara resultatet: " + e.getMessage());
        }
    }

    public void showHistory() {
        try {
            if (Files.exists(historyFile)) {
                String history = Files.readString(historyFile);
                System.out.println("\n--- Matchhistorik ---");
                System.out.println(history);
            } else {
                System.out.println("Det finns ingen matchhistorik ännu.");
            }

        } catch (IOException e) {
            System.out.println("Kunde inte läsa historiken: " + e.getMessage());
        }
    }
}
