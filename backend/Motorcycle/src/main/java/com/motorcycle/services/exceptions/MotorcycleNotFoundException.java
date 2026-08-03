package com.motorcycle.services.exceptions;

public class MotorcycleNotFoundException extends ResourceNotFoundException {

	private static final long serialVersionUID = 1L;

	public MotorcycleNotFoundException(Long id) {
		super("Motorcycle not found with id: " + id);
	}
}
