package com.motorcycle.entities.specifications;

import java.util.HashSet;
import java.util.Set;

import com.motorcycle.entities.enums.DashboardType;
import com.motorcycle.entities.enums.LightingType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;

@Embeddable
public class ElectronicsSpecifications {

	@Enumerated(EnumType.STRING)
	@Column(name = "dashboard_type", length = 30)
	private DashboardType dashboardType;

	@Column(name = "has_connectivity")
	private Boolean connectivity;

	@Enumerated(EnumType.STRING)
	@Column(name = "lighting_type", length = 30)
	private LightingType lightingType;

	@ElementCollection(fetch = FetchType.LAZY)
	@CollectionTable(
			name = "motorcycle_riding_modes",
			joinColumns = @JoinColumn(name = "motorcycle_id")
	)
	@Column(name = "riding_mode", nullable = false, length = 50)
	private Set<String> ridingModes = new HashSet<>();

	@Column(name = "has_traction_control")
	private Boolean tractionControl;

	public DashboardType getDashboardType() { return dashboardType; }
	public void setDashboardType(DashboardType dashboardType) { this.dashboardType = dashboardType; }
	public Boolean getConnectivity() { return connectivity; }
	public void setConnectivity(Boolean connectivity) { this.connectivity = connectivity; }
	public LightingType getLightingType() { return lightingType; }
	public void setLightingType(LightingType lightingType) { this.lightingType = lightingType; }
	public Set<String> getRidingModes() { return ridingModes; }
	public void setRidingModes(Set<String> ridingModes) { this.ridingModes = ridingModes; }
	public Boolean getTractionControl() { return tractionControl; }
	public void setTractionControl(Boolean tractionControl) { this.tractionControl = tractionControl; }
}
