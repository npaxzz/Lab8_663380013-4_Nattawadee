package sqa.driver;

import sqa.main.TemperatureConverter;

public class Temp_Driver {

	public static void main(String[] args) {
		TemperatureConverter Temperature = new TemperatureConverter();
		System.out.println("Convert : Temperature Driver : 0 celsius = 32 fahrenheit ::>> 0 celsius = "
				+ Temperature.convert(0, "celsius", "fahrenheit"));
	}
}