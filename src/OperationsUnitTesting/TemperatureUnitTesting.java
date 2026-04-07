package OperationsUnitTesting;

import OperationsApplication.TemperatureApp;
import org.junit.jupiter.api.Test;

public class TemperatureUnitTesting {
    @Test
    public void celsiusToFahrenheitPass() {
        int inputCelsius = 0;
        double expectedFahrenheit = 32.0;
        double actualFahrenheit = OperationsLibrary.TemperatureConverter.celsiusToFahrenheit(inputCelsius);
        assert actualFahrenheit == expectedFahrenheit : "Expected: " + expectedFahrenheit + ", but got: " + actualFahrenheit;
    }
    @Test
    public void celsiusToFahrenheitFail() {
        double inputCelsius = 32.0;
        double expectedFahrenheit = 0.0;
        double actualFahrenheit = OperationsLibrary.TemperatureConverter.celsiusToFahrenheit(inputCelsius);
        assert actualFahrenheit != expectedFahrenheit : "Expected: " + expectedFahrenheit + ", but got: " + actualFahrenheit;
    }

    @Test
    public void fahrenheitToCelsiusPass() {
        int inputFahrenheit = 32;
        Double expectedCelsius = 0.0;
        Double actualCelsius = OperationsLibrary.TemperatureConverter.fahrenheitToCelsius(inputFahrenheit);
        assert actualCelsius.equals(expectedCelsius) : "Expected: " + expectedCelsius + ", but got: " + actualCelsius;
    }

    @Test
    public void fahrenheitToCelsiusFail() {
        int inputFahrenheit = 0;
        Double expectedCelsius = 32.0;
        Double actualCelsius = OperationsLibrary.TemperatureConverter.fahrenheitToCelsius(inputFahrenheit);
        assert !actualCelsius.equals(expectedCelsius) : "Expected: " + expectedCelsius + ", but got: " + actualCelsius;
    }
}
