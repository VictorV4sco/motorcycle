package com.motorcycle.dtos;

import java.util.Set;

import com.motorcycle.entities.enums.BrakeAssistType;
import com.motorcycle.entities.enums.BrakeType;
import com.motorcycle.entities.enums.WheelType;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ChassisSpecificationsDto(
		@Size(max = 150) String chassisType,
		BrakeType frontBrakeType,
		@Positive Integer frontBrakeDiscCount,
		@Positive Integer frontBrakeDiameterMm,
		BrakeType rearBrakeType,
		@Positive Integer rearBrakeDiscCount,
		@Positive Integer rearBrakeDiameterMm,
		Set<BrakeAssistType> brakeAssists,
		@Size(max = 50) String frontTireSize,
		@Size(max = 50) String rearTireSize,
		WheelType wheelType
) {
}
