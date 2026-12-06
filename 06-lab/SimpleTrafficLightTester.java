import java.util.Scanner;

public class SimpleTrafficLightTester{
    public static void main(String[] args){
        SimpleTrafficLight light = new SimpleTrafficLight();
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println(light);

        System.out.print("Enter the number of traffic light changes: ");
        n = sc.nextInt();

        if (n >= 0) {
            if (n > 0) {
            System.out.print("Changes: ");
            for (int i = 0; i < n; i++) {
                light.next();
                System.out.print(light.getState() + " ");
            }
            System.out.println();
        }
        } else {
            System.out.println("Incorrect data.");
        }
    }
}
