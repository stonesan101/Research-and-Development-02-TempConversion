package OperationsLibrary;

public class TemperatureConverter {
    // convert c to f
    public static double celsiusToFahrenheit(double celsius) {
        return toFixedTwo(celsius * 9 / 5 + 32);
    }
    // convert f to c
    public static double fahrenheitToCelsius(double fahrenheit) {
        return toFixedTwo((fahrenheit - 32) * 5 / 9);
    }
    // truncates decimals to the hundredth place
    private static double toFixedTwo(double temp) {
        double rounded = Math.floor(temp * 100);
        return rounded / 100;
    }
}
