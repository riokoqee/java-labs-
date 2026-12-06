import java.util.Random;

public class SimpleDice{

    Random rd = new Random();
    int die;
    
    public int roll(){
        this.die = rd.nextInt(5) + 1;
        
        return die;
    }
}
