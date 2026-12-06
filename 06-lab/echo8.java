import java.util.Scanner;
import java.util.Locale;

public class echo8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Write a floating number with point as a separator: ");
        float n = sc.nextFloat();

        System.out.println("Number is: " + n);
    }
}
