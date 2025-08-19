package sqa.stub;

import sqa.main.TemperatureConverter;

public class TemperatureStub extends TemperatureConverter {
	@Override
	public double convert(double tempValue, String fromUnit, String toUnit) {
		// 32 fahrenheit = 0 celsius
		return 0;
	}
}
