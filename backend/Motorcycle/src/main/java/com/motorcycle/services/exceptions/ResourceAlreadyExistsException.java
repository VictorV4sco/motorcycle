package com.motorcycle.services.exceptions;

public abstract class ResourceAlreadyExistsException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	protected ResourceAlreadyExistsException(String message) {
		super(message);
	}
}
