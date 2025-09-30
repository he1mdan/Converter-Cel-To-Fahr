package app;

import java.util.Scanner;

public class Main {

    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Degree converter");
        printMenu();
        int choice = scan.nextInt();
        handleChoice(choice);
    }

    private static double convertCelToFahr(double cel) {
        return cel * 9 / 5 + 32;
    }

    private static double convertFahrToCel(double fahr) {
        return (fahr - 32) * 5 / 9;
    }

    private static void printMenu() {
        System.out.println("""
                What operation do you want to perform?
                1: Convert celsius to fahrenheit
                2: Convert fahrenheit to celsius
                """);
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1 -> {
                System.out.print("Enter the number of celsius: ");
                double cel = scan.nextDouble();
                double fahr = convertCelToFahr(cel);
                System.out.printf("\n%.2f celsius = %.2f fahrenheit%n", cel, fahr);
            }
            case 2 -> {
                System.out.print("Enter the number of fahrenheit: ");
                double fahr = scan.nextDouble();
                double cel = convertFahrToCel(fahr);
                System.out.printf("\n%.2f fahrenheit = %.2f celsius%n", fahr, cel);
            }
            default -> System.out.println("Wrong selection, try again!");
        }
    }
}
