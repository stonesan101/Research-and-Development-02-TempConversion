package OperationsLibrary;

public class TemperatureConverter {
    public static double celsiusToFahrenheit(double celsius){
        return toFixedTwo(celsius * 9/5 + 32);
    }
    public static double fahrenheitToCelsius(double fahrenheit){

        return toFixedTwo((fahrenheit - 32) * 5/9);
    }
    private static double toFixedTwo(double temp){
        double rounded = Math.floor(temp * 100);
        return rounded / 100;
    }
}
