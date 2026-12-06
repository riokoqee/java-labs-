import java.util.Scanner;

public class NumberLister{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.println("*** PRINTING NUMBERS FROM 1 TO N ***");

        System.out.print("N?: ");
        n = sc.nextInt();

        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                if (i > 1) {
                    System.out.print(" ");
                }
                System.out.print("" + i);
            }
        } else{
            System.out.println("Input not allowed");
        }
    }
}
