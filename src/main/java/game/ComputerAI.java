package game;
import java.util.concurrent.ThreadLocalRandom;

public class ComputerAI {

    public ActionType chooseAction(){
        int randomNumber = ThreadLocalRandom.current().nextInt(2);

        if(randomNumber == 0){
            return ActionType.ATTACK;
        }else{
            return ActionType.SPECIAL;
        }
    }
}
