package sqa.driver;

import sqa.main.CookingConversionCalculator;

public class Cooking_For_Liquid_Driver {

	public static void main(String[] args) {
		CookingConversionCalculator CookingLiquid = new CookingConversionCalculator();
		System.out.println(
				"getConversionFactor + Convert + LiquidVolumeConverter : CookingConversionCalculator Driver : 5 pint = 2365.88 ml ::>> 2 pint = "
						+ CookingLiquid.convert(5, "liquid", "pint", "ml"));

	}

}
