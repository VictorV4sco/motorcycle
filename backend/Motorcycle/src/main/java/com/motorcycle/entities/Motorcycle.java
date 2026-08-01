package com.motorcycle.entities;

import com.motorcycle.entities.enums.MotorcycleSegment;
import com.motorcycle.entities.specifications.ChassisSpecifications;
import com.motorcycle.entities.specifications.DimensionsSpecifications;
import com.motorcycle.entities.specifications.ElectronicsSpecifications;
import com.motorcycle.entities.specifications.EngineSpecifications;
import com.motorcycle.entities.specifications.TransmissionSpecifications;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
		name = "motorcycles",
		uniqueConstraints = @UniqueConstraint(
				name = "uk_motorcycle_catalog_identity",
				columnNames = { "brand_id", "model", "version", "model_year" }
		)
)
public class Motorcycle {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "brand_id", nullable = false)
	private Brand brand;

	@Column(nullable = false, length = 150)
	private String model;

	@Column(nullable = false, length = 150)
	private String version;

	@Column(name = "model_year", nullable = false)
	private Integer modelYear;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 40)
	private MotorcycleSegment segment;

	@Column(name = "warranty_months")
	private Integer warrantyMonths;

	@Embedded
	private EngineSpecifications engine = new EngineSpecifications();

	@Embedded
	private TransmissionSpecifications transmission = new TransmissionSpecifications();

	@Embedded
	private ChassisSpecifications chassis = new ChassisSpecifications();

	@Embedded
	private DimensionsSpecifications dimensions = new DimensionsSpecifications();

	@Embedded
	private ElectronicsSpecifications electronics = new ElectronicsSpecifications();

	protected Motorcycle() {
	}

	public Motorcycle(Brand brand, String model, String version, Integer modelYear, MotorcycleSegment segment) {
		this.brand = brand;
		this.model = model;
		this.version = version;
		this.modelYear = modelYear;
		this.segment = segment;
	}

	public Long getId() {
		return id;
	}

	public Brand getBrand() {
		return brand;
	}

	public void setBrand(Brand brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public Integer getModelYear() {
		return modelYear;
	}

	public void setModelYear(Integer modelYear) {
		this.modelYear = modelYear;
	}

	public MotorcycleSegment getSegment() {
		return segment;
	}

	public void setSegment(MotorcycleSegment segment) {
		this.segment = segment;
	}

	public Integer getWarrantyMonths() {
		return warrantyMonths;
	}

	public void setWarrantyMonths(Integer warrantyMonths) {
		this.warrantyMonths = warrantyMonths;
	}

	public EngineSpecifications getEngine() {
		return engine;
	}

	public void setEngine(EngineSpecifications engine) {
		this.engine = engine;
	}

	public TransmissionSpecifications getTransmission() {
		return transmission;
	}

	public void setTransmission(TransmissionSpecifications transmission) {
		this.transmission = transmission;
	}

	public ChassisSpecifications getChassis() {
		return chassis;
	}

	public void setChassis(ChassisSpecifications chassis) {
		this.chassis = chassis;
	}

	public DimensionsSpecifications getDimensions() {
		return dimensions;
	}

	public void setDimensions(DimensionsSpecifications dimensions) {
		this.dimensions = dimensions;
	}

	public ElectronicsSpecifications getElectronics() {
		return electronics;
	}

	public void setElectronics(ElectronicsSpecifications electronics) {
		this.electronics = electronics;
	}
}
