import java.util.Scanner;

public class inColumnNumberLister{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int itemsOnRow;

        System.out.println("*** PRINTING NUMBERS FROM 1 TO N ***");

        System.out.print("N?: ");
        n = sc.nextInt();
        itemsOnRow = 0;

        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                if (itemsOnRow == 10) {
                    itemsOnRow = 0;
                    System.out.println();
                }
                if (itemsOnRow > 0) {
                    System.out.print(" ");
                }
                System.out.printf("%5d", i);
                itemsOnRow++;
            }
        } else{
            System.out.println("Input not allowed");
        }
    }
}
