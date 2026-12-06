import java.util.Scanner;

public class LineCharacterReverser{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line;
        String reversedLine;

        System.out.println("Write a sentence: ");
        line = sc.nextLine();
        reversedLine = "";
        int len = line.length();

        for (int i = len - 1; i >= 0; i--) {
            reversedLine = reversedLine + line.charAt(i);
        }
        System.out.print(reversedLine);
    }
}
