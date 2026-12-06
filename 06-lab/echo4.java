import java.util.Scanner;

public class echo4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter three words in the same line: ");
        String first = sc.next();
        String second = sc.next();
        String third = sc.next();
        
        System.out.println(third);
        System.out.println(second);
        System.out.println(first);
    }
}
