import java.util.Scanner;

public class echo7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("enter an integer, a string and a floating point number: ");
        String result = "";
      
        int intType = sc.nextInt();
        String strType = sc.next();
        float floatType = sc.nextFloat();
            
        result = floatType + " " + result + " " + strType + " " + result + " " + intType + " " + result;
        
        System.out.println("output: " + result);
    }
}
