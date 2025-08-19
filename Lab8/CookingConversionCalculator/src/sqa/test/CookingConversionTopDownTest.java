package sqa.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import sqa.main.LiquidVolumeConverter;
import sqa.main.MassConverter;
import sqa.main.TemperatureConverter;
import sqa.stub.LiquidConvertStub;
import sqa.stub.LiquidGetFactorStub;
import sqa.stub.LiquidStub;
import sqa.stub.MassConvertStub;
import sqa.stub.MassGetFactorStub;
import sqa.stub.MassStub;
import sqa.stub.TempConvertStub;
import sqa.stub.TemperatureStub;

public class CookingConversionTopDownTest {

	@Test
	void testTemperatureConverterStub_32F_to_0c() {
		// TemperatureConverter Stub
		TemperatureStub TempStub = new TemperatureStub();
		double expectedResult = 0.0;
		assertEquals(expectedResult, TempStub.convert(32, "fahrenheit", "celsius"));
	}

	@Test
	void testMassConverterStub_1kilogram_to_2_205pound() {
		// MassConverter Stub
		MassStub MassStub = new MassStub();
		double expectedResult = 2.205;
		assertEquals(expectedResult, MassStub.convert(1, "kilogram", "pound"));
	}

	@Test
	void testLiquidVolumeConverterStub_1cup_to_8oz() {
		// LiquidVolumeConverter Stub
		LiquidStub LiquidStub = new LiquidStub();
		double expectedResult = 8;
		assertEquals(expectedResult, LiquidStub.convert(1, "cup", "oz"));
	}

	@Test
	void testTempConvertStub_0c_to_32F() {
		// (TemperatureConverter) Convert Stub
		TempConvertStub TempConvertStub = new TempConvertStub();
		double expectedResult = 32;
		assertEquals(expectedResult, TempConvertStub.convert(0, "celsius", "fahrenheit"));
	}

	@Test
	void testTemperatureConverter_0c_to_32F() {
		// TemperatureConverter No Stub
		TemperatureConverter Temp = new TemperatureConverter();
		double expectedResult = 32;
		assertEquals(expectedResult, Temp.convert(0, "celsius", "fahrenheit"));
	}

	@Test
	void testMassConvertStub_1oz_to_28_349_gram() {
		// (MassConverter) Convert Stub
		MassConvertStub MassConvertStub = new MassConvertStub();
		double expectedResult = 28.349;
		assertEquals(expectedResult, MassConvertStub.convert(1, "oz", "gram"));
	}

	@Test
	void testMassGetFactorStub_1pound_to_0_454_kilogram() {
		// (MassConverter) getConversionFactor Stub
		MassGetFactorStub MassGetFactorStub = new MassGetFactorStub();
		double expectedResult = 0.454;
		assertEquals(expectedResult, MassGetFactorStub.convert(1, "pound", "kilogram"));
	}

	@Test
	void testMassConverter_2pound_to_0_908_kilogram() {
		// MassConverter No Stub
		MassConverter Mass = new MassConverter();
		double expectedResult = 0.908;
		assertEquals(expectedResult, Mass.convert(2, "pound", "kilogram"));
	}

	@Test
	void testLiquidConvertStub_1teaspoon_to_5_ml() {
		// (LiquidVolumeConverter) Convert Stub
		LiquidConvertStub LiquidConvertStub = new LiquidConvertStub();
		double expectedResult = 5;
		assertEquals(expectedResult, LiquidConvertStub.convert(1, "teaspoon", "ml"));
	}

	@Test
	void testLiquidGetFactorStub_1pint_to_473_176_ml() {
		// (LiquidVolumeConverter) getConversionFactor Stub
		LiquidGetFactorStub LiquidGetFactorStub = new LiquidGetFactorStub();
		double expectedResult = 473.176;
		assertEquals(expectedResult, LiquidGetFactorStub.convert(1, "pint", "ml"));
	}

	@Test
	void testLiquidVolumeConverter_2pint_to_946_352_ml() {
		// LiquidVolumeConverter No Stub
		LiquidVolumeConverter Liquid = new LiquidVolumeConverter();
		double expectedResult = 946.352;
		assertEquals(expectedResult, Liquid.convert(2, "pint", "ml"));
	}
}
