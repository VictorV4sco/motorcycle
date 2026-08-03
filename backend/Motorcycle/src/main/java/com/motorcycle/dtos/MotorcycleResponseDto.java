package com.motorcycle.dtos;

import com.motorcycle.entities.enums.MotorcycleSegment;

public record MotorcycleResponseDto(
		Long id,
		Long brandId,
		String brandName,
		String model,
		String version,
		Integer modelYear,
		MotorcycleSegment segment,
		Integer warrantyMonths,
		EngineSpecificationsDto engine,
		TransmissionSpecificationsDto transmission,
		ChassisSpecificationsDto chassis,
		DimensionsSpecificationsDto dimensions,
		ElectronicsSpecificationsDto electronics
) {
}
