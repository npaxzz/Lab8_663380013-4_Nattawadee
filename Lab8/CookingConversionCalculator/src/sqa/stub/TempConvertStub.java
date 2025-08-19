package sqa.stub;

import sqa.main.TemperatureConverter;

public class TempConvertStub extends TemperatureConverter {
	@Override
	public double convert(double tempValue, String fromUnit, String toUnit) {
		// 0 celsius = 32 fahrenheit
		return 32;
	}
}
