import java.util.Scanner;
import java.lang.Math;

public class MyExpCalculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double x;
        double term;
        double sum;
        int termsCount;
        int n;
        double nextTerm;

        System.out.println("""
            *********************************************************
            * computes exp(x) funct. using Taylor series expansion  *
            * reads the  x value from standard input                *
            * print the result on standard output                   *
            *********************************************************
        """);

        System.out.print("Enter a number: ");
        x = sc.nextDouble();

        term = 1.0;
        sum = 1.0;
        termsCount = 1;
        n = 1;
        nextTerm = 0;

        while(Math.abs(term) > 1e-14){

            nextTerm = term * x / n;
            if (Math.abs(nextTerm) < 1e-14) {
                break;
            }

            term = nextTerm;
            sum += term;
            termsCount++;
            n++;

        }

        System.out.println(termsCount +  " terms of the series used");
        System.out.println("1. MyExp(" + x + ") = " + sum);
        System.out.println("2. Math.exp(" + x + ") = " + Math.exp(x));
    }
}
