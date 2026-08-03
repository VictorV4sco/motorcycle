package com.motorcycle.services;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MotorcycleNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public MotorcycleNotFoundException(Long id) {
		super("Motorcycle not found with id: " + id);
	}
}
