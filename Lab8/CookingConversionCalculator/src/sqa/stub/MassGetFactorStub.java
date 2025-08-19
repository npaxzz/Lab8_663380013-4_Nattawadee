package sqa.stub;

import sqa.main.MassConverter;

public class MassGetFactorStub extends MassConverter {
	@Override
	public double getConversionFactor(String fromUnit, String toUnit) {
		// 1 pound = 0.454 kilogram
		return 0.454;
	}
}
