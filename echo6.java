import javax.swing.*;
import java.io.*;
import java.math.*;
import java.util.Scanner;

public class echo6{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String firstNum = JOptionPane.showInputDialog(null, "Enter first floating number: ");
        String secondNum = JOptionPane.showInputDialog(null, "Enter second floating number: ");

        float firstFloatNum = Float.parseFloat(firstNum);
        float secondFloatNum = Float.parseFloat(secondNum);

        float result = firstFloatNum + secondFloatNum;

        int choice = JOptionPane.showConfirmDialog(null, "Do you want to add your entered numbers?", "Confirmation", JOptionPane.YES_NO_OPTION);

        if(choice == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Result: " + result, "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Bye!", "Farewell", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}

