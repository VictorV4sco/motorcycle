package com.motorcycle.entities.specifications;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class DimensionsSpecifications {

	@Column(name = "dry_weight_kg", precision = 7, scale = 2)
	private BigDecimal dryWeightKg;

	@Column(name = "curb_weight_kg", precision = 7, scale = 2)
	private BigDecimal curbWeightKg;

	@Column(name = "fuel_tank_capacity_liters", precision = 6, scale = 2)
	private BigDecimal fuelTankCapacityLiters;

	@Column(name = "fuel_reserve_capacity_liters", precision = 6, scale = 2)
	private BigDecimal fuelReserveCapacityLiters;

	@Column(name = "overall_length_mm")
	private Integer overallLengthMm;

	@Column(name = "overall_width_mm")
	private Integer overallWidthMm;

	@Column(name = "seat_height_mm")
	private Integer seatHeightMm;

	@Column(name = "wheelbase_mm")
	private Integer wheelbaseMm;

	@Column(name = "ground_clearance_mm")
	private Integer groundClearanceMm;

	public BigDecimal getDryWeightKg() { return dryWeightKg; }
	public void setDryWeightKg(BigDecimal dryWeightKg) { this.dryWeightKg = dryWeightKg; }
	public BigDecimal getCurbWeightKg() { return curbWeightKg; }
	public void setCurbWeightKg(BigDecimal curbWeightKg) { this.curbWeightKg = curbWeightKg; }
	public BigDecimal getFuelTankCapacityLiters() { return fuelTankCapacityLiters; }
	public void setFuelTankCapacityLiters(BigDecimal fuelTankCapacityLiters) { this.fuelTankCapacityLiters = fuelTankCapacityLiters; }
	public BigDecimal getFuelReserveCapacityLiters() { return fuelReserveCapacityLiters; }
	public void setFuelReserveCapacityLiters(BigDecimal fuelReserveCapacityLiters) { this.fuelReserveCapacityLiters = fuelReserveCapacityLiters; }
	public Integer getOverallLengthMm() { return overallLengthMm; }
	public void setOverallLengthMm(Integer overallLengthMm) { this.overallLengthMm = overallLengthMm; }
	public Integer getOverallWidthMm() { return overallWidthMm; }
	public void setOverallWidthMm(Integer overallWidthMm) { this.overallWidthMm = overallWidthMm; }
	public Integer getSeatHeightMm() { return seatHeightMm; }
	public void setSeatHeightMm(Integer seatHeightMm) { this.seatHeightMm = seatHeightMm; }
	public Integer getWheelbaseMm() { return wheelbaseMm; }
	public void setWheelbaseMm(Integer wheelbaseMm) { this.wheelbaseMm = wheelbaseMm; }
	public Integer getGroundClearanceMm() { return groundClearanceMm; }
	public void setGroundClearanceMm(Integer groundClearanceMm) { this.groundClearanceMm = groundClearanceMm; }
}
