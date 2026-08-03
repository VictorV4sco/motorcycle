package com.motorcycle.services.exceptions;

public class MotorcycleAlreadyExistsException extends ResourceAlreadyExistsException {

	private static final long serialVersionUID = 1L;

	public MotorcycleAlreadyExistsException(String brand, String model, String version, Integer modelYear) {
		super("Motorcycle already exists: %s %s %s (%d)".formatted(brand, model, version, modelYear));
	}
}
