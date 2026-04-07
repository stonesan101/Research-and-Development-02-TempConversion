package OperationsApplication;

public class TemperatureApp {
    public static void main(String[] args) {
        PerformTemperatureConversion tempConverter = new PerformTemperatureConversion();
        double result = tempConverter.performConversions();
        IO.println("Converted temperature: " + result);
    }
}