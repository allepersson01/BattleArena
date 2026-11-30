package characters;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArcherTest {

    @Test
    void archerNormalAttack(){
        Archer archer = new Archer("Varus");
        for (int i = 0; i < 100; i++) {
            int damage = archer.attack();
            assertTrue(damage >= 6 && damage <= 16);
        }
    }

    @Test
    void archerChargedArrow(){
        Archer archer = new Archer("Varus");
        archer.useSpecialAbility();
        int damage = archer.attack();
        assertTrue(damage >= 35 && damage <= 45);
    }

    @Test
    void archerChargeOnlyOnce(){
        Archer archer = new Archer("Varus");
        archer.useSpecialAbility();
        int chargedDamage = archer.attack(); //första attacken ska göra mer skada
        int damage = archer.attack(); //andra attacken är inte Charged, mindre skada

        assertTrue(chargedDamage >= 35 && chargedDamage <= 45);
        assertTrue(damage >=6 && damage <=16);
    }
}
