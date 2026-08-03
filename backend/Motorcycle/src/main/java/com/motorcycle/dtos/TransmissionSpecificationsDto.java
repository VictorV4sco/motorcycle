package com.motorcycle.dtos;

import com.motorcycle.entities.enums.FinalDriveType;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TransmissionSpecificationsDto(
		@Positive Integer gearCount,
		@Size(max = 150) String clutchType,
		FinalDriveType finalDriveType
) {
}
