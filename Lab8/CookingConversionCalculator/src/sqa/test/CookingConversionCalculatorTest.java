package sqa.test;

import sqa.main.CookingConversionCalculator;

public class CookingConversionCalculatorTest {

	public static void main(String[] args) {
		CookingConversionCalculator Cooking = new CookingConversionCalculator();

		System.out.println("TemperatureConverter : 32 fahrenheit = 0 celsius ::>> 32 fahrenheit = "
				+ Cooking.convert(32, "temperature", "fahrenheit", "celsius"));

		System.out.println("MassConverter : 2 pound = 0.908 kilogram ::>> 2 pound = "
				+ Cooking.convert(2, "mass", "pound", "kilogram"));

		System.out.println("LiquidVolumeConverter : 5 pint = 2365.88 ml ::>> 2 pint = "
				+ Cooking.convert(5, "liquid", "pint", "ml"));

	}

}
