package sqa.stub;

import sqa.main.MassConverter;

public class MassStub extends MassConverter {
	@Override
	public double convert(double massValue, String fromUnit, String toUnit) {
		// 1 kilogram = 2.205 pound
		return 2.205;
	}
}
