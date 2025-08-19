package sqa.driver;

import sqa.main.CookingConversionCalculator;

public class Cooking_For_Mass_Driver {

	public static void main(String[] args) {
		CookingConversionCalculator CookingMass = new CookingConversionCalculator();
		System.out.println(
				"getConversionFactor + Convert + MassConverter : CookingConversionCalculator Driver : 2 pound = 0.908 kilogram ::>> 2 pound = "
						+ CookingMass.convert(2, "mass", "pound", "kilogram"));
	}

}
