import java.util.Scanner;
import java.util.Locale;

public class echo9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in).useLocale(Locale.ITALY);
        float n;

        System.out.println("Write a floating number: ");
        n = sc.nextFloat();
        System.out.println("Your number: " + n);
    }
}
