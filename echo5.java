import java.util.Scanner;

public class echo5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter three floating point numbers in the same line: ");
        float first = sc.nextFloat();
        float second = sc.nextFloat();
        float third = sc.nextFloat();
        float result = first + second + third;
        
        System.out.println(first + " + " + second + " + " + third + " = " + result);
    }
}
