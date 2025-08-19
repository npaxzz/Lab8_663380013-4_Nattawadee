package sqa.stub;

import sqa.main.LiquidVolumeConverter;

public class LiquidConvertStub extends LiquidVolumeConverter {
	@Override
	public double convert(double liquidValue, String fromUnit, String toUnit) {
		// 1 teaspoon = 5 ml
		return 5;
	}
}
