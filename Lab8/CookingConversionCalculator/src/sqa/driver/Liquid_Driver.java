package sqa.driver;

import sqa.main.LiquidVolumeConverter;

public class Liquid_Driver {

	public static void main(String[] args) {
		LiquidVolumeConverter liquid = new LiquidVolumeConverter();
		System.out.println("getConversionFactor + Convert : Liquid Driver : 2 pint = 946.352 ml ::>> 2 pint = "
				+ liquid.convert(2, "pint", "ml"));
	}

}
