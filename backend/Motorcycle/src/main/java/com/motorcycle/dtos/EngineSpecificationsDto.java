package com.motorcycle.dtos;

import java.math.BigDecimal;

import com.motorcycle.entities.enums.CoolingType;
import com.motorcycle.entities.enums.FuelSystemType;
import com.motorcycle.entities.enums.FuelType;
import com.motorcycle.entities.enums.StarterSystemType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EngineSpecificationsDto(
		@Positive Integer displacementCc,
		@DecimalMin(value = "0.0", inclusive = false) BigDecimal maximumPowerCv,
		@Positive Integer maximumPowerRpm,
		@DecimalMin(value = "0.0", inclusive = false) BigDecimal maximumTorqueKgfm,
		@Positive Integer maximumTorqueRpm,
		FuelType fuelType,
		@Positive Integer cylinderCount,
		@Size(max = 100) String cylinderConfiguration,
		CoolingType coolingType,
		@DecimalMin(value = "0.0", inclusive = false) BigDecimal compressionRatio,
		FuelSystemType fuelSystemType,
		StarterSystemType starterSystemType
) {
}
