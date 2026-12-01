package characters;

public class Warrior extends Character{

    private boolean defending = false;

    public Warrior(String name) {
        super(name, 120);
    }

    private void defend(){
        defending = true;
    }

    @Override
    public void takeDamage(int damage){
        if(defending){
            damage = (damage/2);
            defending = false;
        }
        super.takeDamage(damage);
    }

    @Override
    public int attack() {
        return java.util.concurrent.ThreadLocalRandom
                .current()
                .nextInt(5, 16);
    }

    @Override
    public void useSpecialAbility(){
        defend();
    }
}
