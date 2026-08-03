package com.motorcycle.dtos;

import com.motorcycle.entities.enums.MotorcycleSegment;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record MotorcycleRequestDto(
		@NotBlank @Size(max = 100) String brandName,
		@NotBlank @Size(max = 150) String model,
		@NotBlank @Size(max = 150) String version,
		@NotNull @Min(1885) @Max(2100) Integer modelYear,
		@NotNull MotorcycleSegment segment,
		@PositiveOrZero Integer warrantyMonths,
		@NotNull @Valid EngineSpecificationsDto engine,
		@NotNull @Valid TransmissionSpecificationsDto transmission,
		@NotNull @Valid ChassisSpecificationsDto chassis,
		@NotNull @Valid DimensionsSpecificationsDto dimensions,
		@NotNull @Valid ElectronicsSpecificationsDto electronics
) {
}
