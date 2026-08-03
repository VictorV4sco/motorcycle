package com.motorcycle.controllers.handlers;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.motorcycle.dtos.ApiErrorResponseDto;
import com.motorcycle.services.exceptions.ResourceAlreadyExistsException;
import com.motorcycle.services.exceptions.ResourceNotFoundException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiErrorResponseDto> handleResourceNotFound(
			ResourceNotFoundException exception,
			HttpServletRequest request
	) {
		return buildResponse(
				HttpStatus.NOT_FOUND,
				exception.getMessage(),
				request.getRequestURI(),
				Map.of()
		);
	}

	@ExceptionHandler(ResourceAlreadyExistsException.class)
	public ResponseEntity<ApiErrorResponseDto> handleResourceAlreadyExists(
			ResourceAlreadyExistsException exception,
			HttpServletRequest request
	) {
		return buildResponse(
				HttpStatus.CONFLICT,
				exception.getMessage(),
				request.getRequestURI(),
				Map.of()
		);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiErrorResponseDto> handleDataIntegrityViolation(
			DataIntegrityViolationException exception,
			HttpServletRequest request
	) {
		return buildResponse(
				HttpStatus.CONFLICT,
				"The operation conflicts with existing data",
				request.getRequestURI(),
				Map.of()
		);
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiErrorResponseDto> handleConstraintViolation(
			ConstraintViolationException exception,
			HttpServletRequest request
	) {
		Map<String, String> errors = new LinkedHashMap<>();
		exception.getConstraintViolations().forEach(violation ->
				errors.put(violation.getPropertyPath().toString(), violation.getMessage())
		);
		return buildResponse(
				HttpStatus.BAD_REQUEST,
				"Request validation failed",
				request.getRequestURI(),
				errors
		);
	}

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException exception,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request
	) {
		Map<String, String> errors = new LinkedHashMap<>();
		exception.getBindingResult().getFieldErrors().forEach(error ->
				errors.putIfAbsent(error.getField(), error.getDefaultMessage())
		);
		String path = request instanceof ServletWebRequest servletRequest
				? servletRequest.getRequest().getRequestURI()
				: "";
		return ResponseEntity.badRequest().body(createBody(
				HttpStatus.BAD_REQUEST,
				"Request validation failed",
				path,
				errors
		));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiErrorResponseDto> handleUnexpectedException(
			Exception exception,
			HttpServletRequest request
	) {
		return buildResponse(
				HttpStatus.INTERNAL_SERVER_ERROR,
				"An unexpected error occurred",
				request.getRequestURI(),
				Map.of()
		);
	}

	private ResponseEntity<ApiErrorResponseDto> buildResponse(
			HttpStatus status,
			String message,
			String path,
			Map<String, String> fieldErrors
	) {
		return ResponseEntity.status(status).body(createBody(status, message, path, fieldErrors));
	}

	private ApiErrorResponseDto createBody(
			HttpStatus status,
			String message,
			String path,
			Map<String, String> fieldErrors
	) {
		return new ApiErrorResponseDto(
				Instant.now(),
				status.value(),
				status.getReasonPhrase(),
				message,
				path,
				fieldErrors
		);
	}
}
