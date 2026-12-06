import java.util.Scanner;

public class risk{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the name of the first player: ");
        String p1 = sc.next();
        
        System.out.print("Enter the name of the second player: ");
        String p2 = sc.next();
        
        sc.close();
        
        Dice d = new Dice();
        
        int r1_1 = d.roll();
        int r1_2 = d.roll();
        int r1_3 = d.roll();
        String r1 = r1_1 + " " + r1_2 + " " + r1_3;
        System.out.println(p1 + "'s dice rolls: " + r1);
        
        int r2_1 = d.roll();
        int r2_2 = d.roll();
        int r2_3 = d.roll();
        String r2 = r2_1 + " " + r2_2 + " " + r2_3;
        System.out.println(p2 + "'s dice rolls: " + r2);
      
        String winner = d.winner(p1, p2, r1, r2);
        
        System.out.println(winner);
    }
}
