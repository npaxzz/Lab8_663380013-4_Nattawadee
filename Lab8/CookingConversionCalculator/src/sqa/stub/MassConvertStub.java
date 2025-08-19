package sqa.stub;

import sqa.main.MassConverter;

public class MassConvertStub extends MassConverter {
	@Override
	public double convert(double massValue, String fromUnit, String toUnit) {
		// 1 oz = 28.349 gram
		return 28.349;
	}
}
