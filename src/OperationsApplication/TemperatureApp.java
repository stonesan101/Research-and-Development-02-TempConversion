package OperationsApplication;

public class TemperatureApp {
    static void main(String[] args) {
        PerformTemperatureConversion tempConverter = new PerformTemperatureConversion();
        // get user input and returns the converted number
        double result = tempConverter.performConversions();
        // prints the result
        IO.println("Converted temperature: " + result);
    }
}