package com.motorcycle.entities.specifications;

import java.math.BigDecimal;

import com.motorcycle.entities.enums.CoolingType;
import com.motorcycle.entities.enums.FuelSystemType;
import com.motorcycle.entities.enums.FuelType;
import com.motorcycle.entities.enums.StarterSystemType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Embeddable
public class EngineSpecifications {

	@Column(name = "displacement_cc")
	private Integer displacementCc;

	@Column(name = "maximum_power_cv", precision = 8, scale = 2)
	private BigDecimal maximumPowerCv;

	@Column(name = "maximum_power_rpm")
	private Integer maximumPowerRpm;

	@Column(name = "maximum_torque_kgfm", precision = 8, scale = 2)
	private BigDecimal maximumTorqueKgfm;

	@Column(name = "maximum_torque_rpm")
	private Integer maximumTorqueRpm;

	@Enumerated(EnumType.STRING)
	@Column(name = "fuel_type", length = 30)
	private FuelType fuelType;

	@Column(name = "cylinder_count")
	private Integer cylinderCount;

	@Column(name = "cylinder_configuration", length = 100)
	private String cylinderConfiguration;

	@Enumerated(EnumType.STRING)
	@Column(name = "cooling_type", length = 30)
	private CoolingType coolingType;

	@Column(name = "compression_ratio", precision = 6, scale = 2)
	private BigDecimal compressionRatio;

	@Enumerated(EnumType.STRING)
	@Column(name = "fuel_system_type", length = 40)
	private FuelSystemType fuelSystemType;

	@Enumerated(EnumType.STRING)
	@Column(name = "starter_system_type", length = 40)
	private StarterSystemType starterSystemType;

	public Integer getDisplacementCc() { return displacementCc; }
	public void setDisplacementCc(Integer displacementCc) { this.displacementCc = displacementCc; }
	public BigDecimal getMaximumPowerCv() { return maximumPowerCv; }
	public void setMaximumPowerCv(BigDecimal maximumPowerCv) { this.maximumPowerCv = maximumPowerCv; }
	public Integer getMaximumPowerRpm() { return maximumPowerRpm; }
	public void setMaximumPowerRpm(Integer maximumPowerRpm) { this.maximumPowerRpm = maximumPowerRpm; }
	public BigDecimal getMaximumTorqueKgfm() { return maximumTorqueKgfm; }
	public void setMaximumTorqueKgfm(BigDecimal maximumTorqueKgfm) { this.maximumTorqueKgfm = maximumTorqueKgfm; }
	public Integer getMaximumTorqueRpm() { return maximumTorqueRpm; }
	public void setMaximumTorqueRpm(Integer maximumTorqueRpm) { this.maximumTorqueRpm = maximumTorqueRpm; }
	public FuelType getFuelType() { return fuelType; }
	public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }
	public Integer getCylinderCount() { return cylinderCount; }
	public void setCylinderCount(Integer cylinderCount) { this.cylinderCount = cylinderCount; }
	public String getCylinderConfiguration() { return cylinderConfiguration; }
	public void setCylinderConfiguration(String cylinderConfiguration) { this.cylinderConfiguration = cylinderConfiguration; }
	public CoolingType getCoolingType() { return coolingType; }
	public void setCoolingType(CoolingType coolingType) { this.coolingType = coolingType; }
	public BigDecimal getCompressionRatio() { return compressionRatio; }
	public void setCompressionRatio(BigDecimal compressionRatio) { this.compressionRatio = compressionRatio; }
	public FuelSystemType getFuelSystemType() { return fuelSystemType; }
	public void setFuelSystemType(FuelSystemType fuelSystemType) { this.fuelSystemType = fuelSystemType; }
	public StarterSystemType getStarterSystemType() { return starterSystemType; }
	public void setStarterSystemType(StarterSystemType starterSystemType) { this.starterSystemType = starterSystemType; }
}
