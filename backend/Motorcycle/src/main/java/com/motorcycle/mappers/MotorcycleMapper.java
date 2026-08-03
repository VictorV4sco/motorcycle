package com.motorcycle.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import com.motorcycle.dtos.ChassisSpecificationsDto;
import com.motorcycle.dtos.DimensionsSpecificationsDto;
import com.motorcycle.dtos.ElectronicsSpecificationsDto;
import com.motorcycle.dtos.EngineSpecificationsDto;
import com.motorcycle.dtos.MotorcycleRequestDto;
import com.motorcycle.dtos.MotorcycleResponseDto;
import com.motorcycle.dtos.TransmissionSpecificationsDto;
import com.motorcycle.entities.Motorcycle;
import com.motorcycle.entities.specifications.ChassisSpecifications;
import com.motorcycle.entities.specifications.DimensionsSpecifications;
import com.motorcycle.entities.specifications.ElectronicsSpecifications;
import com.motorcycle.entities.specifications.EngineSpecifications;
import com.motorcycle.entities.specifications.TransmissionSpecifications;

@Mapper(
		componentModel = MappingConstants.ComponentModel.SPRING,
		unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface MotorcycleMapper {

	@Mapping(target = "brand", ignore = true)
	@Mapping(target = "model", expression = "java(source.model().trim())")
	@Mapping(target = "version", expression = "java(source.version().trim())")
	void updateEntity(MotorcycleRequestDto source, @MappingTarget Motorcycle target);

	@Mapping(target = "brandId", source = "brand.id")
	@Mapping(target = "brandName", source = "brand.name")
	MotorcycleResponseDto toResponseDto(Motorcycle source);

	EngineSpecifications toEntity(EngineSpecificationsDto source);

	EngineSpecificationsDto toDto(EngineSpecifications source);

	TransmissionSpecifications toEntity(TransmissionSpecificationsDto source);

	TransmissionSpecificationsDto toDto(TransmissionSpecifications source);

	ChassisSpecifications toEntity(ChassisSpecificationsDto source);

	ChassisSpecificationsDto toDto(ChassisSpecifications source);

	DimensionsSpecifications toEntity(DimensionsSpecificationsDto source);

	DimensionsSpecificationsDto toDto(DimensionsSpecifications source);

	ElectronicsSpecifications toEntity(ElectronicsSpecificationsDto source);

	ElectronicsSpecificationsDto toDto(ElectronicsSpecifications source);
}
