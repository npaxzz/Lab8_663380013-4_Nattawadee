package sqa.driver;

import sqa.main.MassConverter;

public class Mass_Driver {

	public static void main(String[] args) {
		MassConverter mass = new MassConverter();
		System.out.println("getConversionFactor + Convert : Mass Driver : 2 oz = 56.698 gram ::>> 2 oz = "
				+ mass.convert(2, "oz", "gram"));
	}

}
