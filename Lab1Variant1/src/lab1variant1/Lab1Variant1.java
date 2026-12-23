/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab1variant1;

import java.util.Locale;
import java.util.Scanner;

public class Lab1Variant1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Practical Work #1. Variant 1");

        Double x = readDouble(scanner, "Enter X (number): ");
        if (x == null) {
            return;
        }

        Double a = readDouble(scanner, "Enter A (number): ");
        if (a == null) {
            return;
        }

        Double b = readDouble(scanner, "Enter B (number): ");
        if (b == null) {
            return;
        }

        double y;
        if (x >= 5) {
            double denominator = 6.0 * Math.pow(a + b, 2);
            if (denominator == 0.0) {
                System.out.println("Error: no solution (division by zero, a + b = 0).");
                return;
            }
            y = (5.0 * Math.pow(x, 2)) / denominator;
        } else {
            y = Math.pow(x, 3) * (a + b);
        }

        if (Double.isNaN(y) || Double.isInfinite(y)) {
            System.out.println("Error: no solution or value out of range.");
            return;
        }

        System.out.printf(Locale.US, "Y = %.4f%n", y);
    }

    private static Double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextDouble()) {
            System.out.println("Error: invalid input (number expected).");
            return null;
        }
        return scanner.nextDouble();
    }
}
