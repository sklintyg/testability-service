package se.inera.intyg.testabilityservice.application.unit;

import java.util.List;

public class SampleUnitData {

	private static final List<UnitDto> UNITS = List.of(
			new UnitDto("TSTNMT2321000156-ALMC", "Alfa Medicincentrum"),
			new UnitDto("TSTNMT2321000156-10AM", "Alfa Allergimottagningen"),
			new UnitDto("TSTNMT2321000156-ALHM", "Alfa Hudmottagningen"),
			new UnitDto("TSTNMT2321000156-ALIM", "Alfa Infektionsmottagningen")
	);

	public static List<UnitDto> getUnits() {
		return UNITS;
	}
}
