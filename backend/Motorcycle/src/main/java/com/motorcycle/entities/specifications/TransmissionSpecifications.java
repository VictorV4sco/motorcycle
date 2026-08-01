package com.motorcycle.entities.specifications;

import com.motorcycle.entities.enums.FinalDriveType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Embeddable
public class TransmissionSpecifications {

	@Column(name = "gear_count")
	private Integer gearCount;

	@Column(name = "clutch_type", length = 150)
	private String clutchType;

	@Enumerated(EnumType.STRING)
	@Column(name = "final_drive_type", length = 30)
	private FinalDriveType finalDriveType;

	public Integer getGearCount() { return gearCount; }
	public void setGearCount(Integer gearCount) { this.gearCount = gearCount; }
	public String getClutchType() { return clutchType; }
	public void setClutchType(String clutchType) { this.clutchType = clutchType; }
	public FinalDriveType getFinalDriveType() { return finalDriveType; }
	public void setFinalDriveType(FinalDriveType finalDriveType) { this.finalDriveType = finalDriveType; }
}
