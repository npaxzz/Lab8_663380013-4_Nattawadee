package sqa.driver;

import sqa.main.CookingConversionCalculator;

public class Cooking_For_Temp_Driver {

	public static void main(String[] args) {
		CookingConversionCalculator CookingTemp = new CookingConversionCalculator();
		System.out.println(
				"TemperatureConverter + Convert : CookingConversionCalculator Driver : 32 fahrenheit = 0 celsius ::>> 32 fahrenheit = "
						+ CookingTemp.convert(32, "temperature", "fahrenheit", "celsius"));
	}

}
