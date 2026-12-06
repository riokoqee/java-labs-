import java.util.Scanner;

public class echo2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Write a text: ");
        
        String text = sc.nextLine();
        System.out.println(text);
        
        sc.close();
    }
}
