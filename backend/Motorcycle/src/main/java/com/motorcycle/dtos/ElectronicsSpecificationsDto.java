package com.motorcycle.dtos;

import java.util.Set;

import com.motorcycle.entities.enums.DashboardType;
import com.motorcycle.entities.enums.LightingType;
import jakarta.validation.constraints.NotBlank;

public record ElectronicsSpecificationsDto(
		DashboardType dashboardType,
		Boolean connectivity,
		LightingType lightingType,
		Set<@NotBlank String> ridingModes,
		Boolean tractionControl
) {
}
