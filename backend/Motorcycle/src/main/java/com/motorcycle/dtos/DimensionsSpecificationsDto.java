package com.motorcycle.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;

public record DimensionsSpecificationsDto(
		@DecimalMin(value = "0.0", inclusive = false) BigDecimal dryWeightKg,
		@DecimalMin(value = "0.0", inclusive = false) BigDecimal curbWeightKg,
		@DecimalMin(value = "0.0", inclusive = false) BigDecimal fuelTankCapacityLiters,
		@DecimalMin(value = "0.0", inclusive = false) BigDecimal fuelReserveCapacityLiters,
		@Positive Integer overallLengthMm,
		@Positive Integer overallWidthMm,
		@Positive Integer seatHeightMm,
		@Positive Integer wheelbaseMm,
		@Positive Integer groundClearanceMm
) {
}
