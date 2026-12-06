import java.util.Scanner;

public class TriangleClassifier{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        int c;
        String side;
        String angle;
        int hypotenuse;
        int leg1;
        int leg2;

        System.out.print("Type first number: ");
        a = sc.nextInt();
        System.out.print("Type second number: ");
        b = sc.nextInt();
        System.out.print("Type third number: ");
        c = sc.nextInt();

        side = "";
        angle = "";

        hypotenuse = 0;
        leg1 = 0;
        leg2 = 0;

        if (a >= b && a >= c) {
            hypotenuse = a;
            leg1 = b;
            leg2 = c;
        } else if (b >= a && b >= c) {
            hypotenuse = b;
            leg1 = a;
            leg2 = c;
        } else {
            hypotenuse = c;
            leg1 = b;
            leg2 = a;
        }

        if (a + b > c && a + c > b && b + c > a) {
            if ((a == b && b != c) || (a == c && c != b) || (b == c && c != a)) {
                side = "isosceles";
            } else if (a == b & b == c) {
                side = "equilateral";
            } else {
                side = "scalene";
            }

            if ((leg1 * leg1) + (leg2 * leg2) == (hypotenuse * hypotenuse)) {
                angle = "right";
            } else if ((leg1 * leg1) + (leg2 * leg2) > (hypotenuse * hypotenuse)) {
                angle = "acute";
            } else if ((leg1 * leg1) + (leg2 * leg2) < (hypotenuse * hypotenuse)){
                angle = "obtuse";
            }

            if ("equilateral".equals(side)) {
                System.out.println("equilateral triangle");
            } else {
                System.out.println(a + ", " + b + ", " + c + ": " + angle + " " + side + " triangle");
            }

        } else {
            System.out.println("Not a triangle!");
        }


    }
}
