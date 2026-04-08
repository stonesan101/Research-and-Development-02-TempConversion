package OperationsApplication;

import OperationsLibrary.TemperatureConverter;

import java.util.Scanner;

public class PerformTemperatureConversion {
    Scanner sc = new Scanner(System.in);
    public double performConversions() {
        int conversionType = getUserInputAsInt("Enter conversion type ( 1: C to F or 2: F to C): ");

        // returns the result of the switch case
        return switch (conversionType) {
            case 1: {
                double temperature = getUserInputAsDouble("Enter the temperature in C to convert: ");
                yield TemperatureConverter.celsiusToFahrenheit(temperature);
            }
            case 2: {
                double temperature = getUserInputAsDouble("Enter the temperature in F to convert: ");
                yield TemperatureConverter.fahrenheitToCelsius(temperature);
            }
            // if the user enters an invalid int recursively call the function
            default: {
                IO.println("Invalid conversion type. Please enter 1 or 2.");
                yield performConversions();
            }
        };
    }


    private String getUserInput(String prompt) {
        IO.println(prompt);
        return sc.nextLine();
    }

    private int getUserInputAsInt(String prompt) {
        // loops until a valid input is given
        while (true) {
            try {
                return Integer.parseInt(getUserInput(prompt));
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private double getUserInputAsDouble(String prompt) {
        // loops until a valid input is given
        while (true) {
            try {
                return Double.parseDouble(getUserInput(prompt));
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
