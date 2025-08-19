package sqa.driver;

import sqa.main.LiquidVolumeConverter;

public class LiquidConvert_Driver {

	public static void main(String[] args) {
		LiquidVolumeConverter liquid = new LiquidVolumeConverter();
		System.out.println("getConversionFactor : LiquidConvert Driver : 1 pint = 473.176 ml ::>> 1 pint = "
				+ liquid.getConversionFactor("pint", "ml"));
	}

}
