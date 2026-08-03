package com.motorcycle.services.exceptions;

public abstract class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	protected ResourceNotFoundException(String message) {
		super(message);
	}
}
