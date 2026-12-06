import java.util.Scanner;

public class WordsLineReverser{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("input: ");
        
        String result = "";
        
        while (sc.hasNext()){
            String token = sc.next();
            result = token + " " + result; 
        }
        
        System.out.println("output: " + result);
        sc.close();
    }
}
