package characters;
import org.junit.jupiter.api.Test;
import server.MatchResult;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WarriorTest {
        @Test
            void warriorTakesDamage(){
            Warrior warrior = new Warrior("Alle");
            warrior.takeDamage(30);
            assertEquals(90,warrior.getHp());
        }

        @Test
            void warriorDefendReducesDamage() {

            Warrior warrior = new Warrior("Alle");

            warrior.useSpecialAbility();
            warrior.takeDamage(40);

            assertEquals(100, warrior.getHp());
        }

        @Test
            void warriorAttackRandomizer(){
                Warrior warrior = new Warrior("Alle");
                for (int i = 0; i < 100; i++) {
                    int damage = warrior.attack();

                    assertTrue(damage >= 5 && damage <= 15); //testar om attacken gjorde mellan 5-15 damage under 100 varv

            }
        }

        @Test
            void defendOnlyOnce(){
            Warrior warrior = new Warrior("Alle");
            warrior.useSpecialAbility();
            warrior.takeDamage(40); // han tar halv damage eftersom defend är true
            warrior.takeDamage(40); // tar full damage eftersom defend är false igen
            assertEquals(60, warrior.getHp());
        }

        @Test
            void warriorSpecialAbility(){
            Warrior warrior = new Warrior("Alle");
            warrior.useSpecialAbility();
            warrior.takeDamage(40);
            assertEquals(100, warrior.getHp());
        }
    @Test
    void warriorShouldHaveName() {
        Warrior warrior = new Warrior("Testare");
        assertEquals("Testare", warrior.getName());
    }
    @Test
    void shouldReturnCorrectWinner() {
        MatchResult result = new MatchResult(
                "Alle", "Warrior", "Mage", "Alle", 3
        );

        assertEquals("Alle", result.getWinner());
    }
    @Test
    void shouldReturnNumberOfRounds() {
        MatchResult result = new MatchResult(
                "Alle", "Warrior", "Mage", "Alle", 3
        );

        assertEquals(3, result.getRounds());
    }
}
