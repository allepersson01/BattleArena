package characters;
import java.util.concurrent.ThreadLocalRandom;

public class Mage extends Character{

    public Mage(String name){
        super(name, 90);
    }

    @Override
    public int attack(){
        return ThreadLocalRandom.current().nextInt(8,19);
    }

    @Override
    public void useSpecialAbility(){
        heal(20);
    }
}
