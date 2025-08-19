package sqa.driver;

import sqa.main.MassConverter;

public class MassConvert_Driver {

	public static void main(String[] args) {
		MassConverter MassConvert = new MassConverter();
		System.out.println("getConversionFactor : MassConvert Driver : 1 oz = 28.349 gram ::>> 1 oz = "
				+ MassConvert.getConversionFactor("oz", "gram"));
	}

}
