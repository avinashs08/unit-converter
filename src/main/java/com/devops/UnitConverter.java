package com.devops;

import java.util.Scanner;

public class UnitConverter {

    // Meter to Kilometer
    public static double meterToKilometer(double meter) {
        return meter / 1000;
    }

    // Kilometer to Meter
    public static double kilometerToMeter(double kilometer) {
        return kilometer * 1000;
    }

    // Kilogram to Gram
    public static double kilogramToGram(double kilogram) {
        return kilogram * 1000;
    }

    // Gram to Kilogram
    public static double gramToKilogram(double gram) {
        return gram / 1000;
    }

    // Compatibility methods for Maven tests
    public static double meterToKm(double meter) {
        return meterToKilometer(meter);
    }

    public static double kmToMeter(double kilometer) {
        return kilometerToMeter(kilometer);
    }

    public static double kgToGram(double kg) {
        return kilogramToGram(kg);
    }

    public static double gramToKg(double gram) {
        return gramToKilogram(gram);
    }

    // Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== UNIT CONVERTER =====");
        System.out.println("1. Meter to Kilometer");
        System.out.println("2. Kilometer to Meter");
        System.out.println("3. Kilogram to Gram");
        System.out.println("4. Gram to Kilogram");
        System.out.println("5. Celsius to Fahrenheit");
        System.out.println("6. Fahrenheit to Celsius");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        double result = 0;

        switch (choice) {

            case 1:
                result = meterToKilometer(value);
                break;

            case 2:
                result = kilometerToMeter(value);
                break;

            case 3:
                result = kilogramToGram(value);
                break;

            case 4:
                result = gramToKilogram(value);
                break;

            case 5:
                result = celsiusToFahrenheit(value);
                break;

            case 6:
                result = fahrenheitToCelsius(value);
                break;

            default:
                System.out.println("Invalid choice!");
                scanner.close();
                return;
        }

        System.out.println("Converted result: " + result);

        scanner.close();
    }
}
