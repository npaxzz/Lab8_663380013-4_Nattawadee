package sqa.stub;

import sqa.main.LiquidVolumeConverter;

public class LiquidGetFactorStub extends LiquidVolumeConverter {
	@Override
	public double getConversionFactor(String fromUnit, String toUnit) {
		// 1 pint = 473.176 kilogram
		return 473.176;
	}
}
