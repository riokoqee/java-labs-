import java.util.Scanner;

public class SimpleDiceTester{
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
    
        SimpleDice d = new SimpleDice();
        
        System.out.print("Enter the number of rolls: ");
        int num = sc.nextInt();
        
        String roll = "";
        
        while(num > 0){
            roll = roll + d.roll() + " ";
            num--;
        }
        
        System.out.println("Rolls: " + roll);
    }
}
