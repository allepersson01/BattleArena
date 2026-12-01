package characters;

import java.util.concurrent.ThreadLocalRandom;

public class Archer extends Character{

    private boolean chargedArrow = false;

    public Archer(String name){
        super(name, 100);
    }

    @Override
    public int attack(){
        if(chargedArrow){
            chargedArrow = false;
            return ThreadLocalRandom.current().nextInt(35,46);
        }
        return ThreadLocalRandom.current().nextInt(6,17);
    }

    @Override
    public void useSpecialAbility(){
        chargedArrow = true;
    }
}
