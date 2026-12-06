import java.util.Scanner;

public class PrimeNumberRecognizer{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        boolean state;

        System.out.println("Write a number to check if it is a prime number or not: ");
        n = sc.nextInt();
        state = true;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                state = false;
                break;
            }
        }

        if (n < 2) {
            System.out.println("Your number is not a prime.");
        } else if (state == false) {
            System.out.println("Your number is not a prime.");
        } else {
            System.out.println("Your number is prime.");
        }
    }
}
