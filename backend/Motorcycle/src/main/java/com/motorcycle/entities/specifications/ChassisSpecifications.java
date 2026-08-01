package com.motorcycle.entities.specifications;

import java.util.HashSet;
import java.util.Set;

import com.motorcycle.entities.enums.BrakeAssistType;
import com.motorcycle.entities.enums.BrakeType;
import com.motorcycle.entities.enums.WheelType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;

@Embeddable
public class ChassisSpecifications {

	@Column(name = "chassis_type", length = 150)
	private String chassisType;

	@Enumerated(EnumType.STRING)
	@Column(name = "front_brake_type", length = 20)
	private BrakeType frontBrakeType;

	@Column(name = "front_brake_disc_count")
	private Integer frontBrakeDiscCount;

	@Column(name = "front_brake_diameter_mm")
	private Integer frontBrakeDiameterMm;

	@Enumerated(EnumType.STRING)
	@Column(name = "rear_brake_type", length = 20)
	private BrakeType rearBrakeType;

	@Column(name = "rear_brake_disc_count")
	private Integer rearBrakeDiscCount;

	@Column(name = "rear_brake_diameter_mm")
	private Integer rearBrakeDiameterMm;

	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(
			name = "motorcycle_brake_assists",
			joinColumns = @JoinColumn(name = "motorcycle_id")
	)
	@Enumerated(EnumType.STRING)
	@Column(name = "brake_assist", nullable = false, length = 30)
	private Set<BrakeAssistType> brakeAssists = new HashSet<>();

	@Column(name = "front_tire_size", length = 50)
	private String frontTireSize;

	@Column(name = "rear_tire_size", length = 50)
	private String rearTireSize;

	@Enumerated(EnumType.STRING)
	@Column(name = "wheel_type", length = 20)
	private WheelType wheelType;

	public String getChassisType() { return chassisType; }
	public void setChassisType(String chassisType) { this.chassisType = chassisType; }
	public BrakeType getFrontBrakeType() { return frontBrakeType; }
	public void setFrontBrakeType(BrakeType frontBrakeType) { this.frontBrakeType = frontBrakeType; }
	public Integer getFrontBrakeDiscCount() { return frontBrakeDiscCount; }
	public void setFrontBrakeDiscCount(Integer frontBrakeDiscCount) { this.frontBrakeDiscCount = frontBrakeDiscCount; }
	public Integer getFrontBrakeDiameterMm() { return frontBrakeDiameterMm; }
	public void setFrontBrakeDiameterMm(Integer frontBrakeDiameterMm) { this.frontBrakeDiameterMm = frontBrakeDiameterMm; }
	public BrakeType getRearBrakeType() { return rearBrakeType; }
	public void setRearBrakeType(BrakeType rearBrakeType) { this.rearBrakeType = rearBrakeType; }
	public Integer getRearBrakeDiscCount() { return rearBrakeDiscCount; }
	public void setRearBrakeDiscCount(Integer rearBrakeDiscCount) { this.rearBrakeDiscCount = rearBrakeDiscCount; }
	public Integer getRearBrakeDiameterMm() { return rearBrakeDiameterMm; }
	public void setRearBrakeDiameterMm(Integer rearBrakeDiameterMm) { this.rearBrakeDiameterMm = rearBrakeDiameterMm; }
	public Set<BrakeAssistType> getBrakeAssists() { return brakeAssists; }
	public void setBrakeAssists(Set<BrakeAssistType> brakeAssists) { this.brakeAssists = brakeAssists; }
	public String getFrontTireSize() { return frontTireSize; }
	public void setFrontTireSize(String frontTireSize) { this.frontTireSize = frontTireSize; }
	public String getRearTireSize() { return rearTireSize; }
	public void setRearTireSize(String rearTireSize) { this.rearTireSize = rearTireSize; }
	public WheelType getWheelType() { return wheelType; }
	public void setWheelType(WheelType wheelType) { this.wheelType = wheelType; }
}
