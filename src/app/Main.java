package app;

import java.util.Scanner;

public class Main {

    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Degree converter");
        convertFahrToCel();
    }

    private static void convertFahrToCel() {
        System.out.print("Enter the number of fahrenheit: ");
        double fahr = scan.nextDouble();
        double cel = (fahr - 32) * 5 / 9;
        System.out.printf("\n%.2f fahrenheit = %.2f celsius%n", fahr, cel);
    }
}
