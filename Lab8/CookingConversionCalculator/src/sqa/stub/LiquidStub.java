package sqa.stub;

import sqa.main.LiquidVolumeConverter;

public class LiquidStub extends LiquidVolumeConverter {
	@Override
	public double convert(double liquidValue, String fromUnit, String toUnit) {
		// 1 cup = 8 oz
		return 8;
	}
}
