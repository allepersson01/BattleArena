package characters;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MageTest {

    @Test
    void mageHeal(){
        Mage mage = new Mage("Veigar");
        mage.takeDamage(40);
        mage.useSpecialAbility();
        assertEquals(70, mage.getHp());
    }

    @Test
    void mageNoHealAboveMaxHP(){
        Mage mage = new Mage("Veigar");
        mage.takeDamage(10);
        mage.useSpecialAbility();
        assertEquals(90, mage.getHp());
    }

    @Test
    void mageAttackRandomizer(){
        Mage mage = new Mage("Veigar");
        for (int i = 0; i < 100; i++) {
            int damage = mage.attack();

            assertTrue(damage >= 8 && damage <= 18); //testar om attacken gjorde mellan 8-18 damage under 100 varv
        }
    }
}
