package com.motorcycle.controllers;

import java.net.URI;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.motorcycle.dtos.MotorcycleRequestDto;
import com.motorcycle.dtos.MotorcycleResponseDto;
import com.motorcycle.dtos.PageResponseDto;
import com.motorcycle.services.MotorcycleService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

@Validated
@RestController
@RequestMapping("/api/motorcycles")
public class MotorcycleController {

	private static final int PAGE_SIZE = 20;

	private final MotorcycleService motorcycleService;

	public MotorcycleController(MotorcycleService motorcycleService) {
		this.motorcycleService = motorcycleService;
	}

	@PostMapping
	public ResponseEntity<MotorcycleResponseDto> create(
			@Valid @RequestBody MotorcycleRequestDto request
	) {
		MotorcycleResponseDto response = motorcycleService.create(request);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(response.id())
				.toUri();
		return ResponseEntity.created(location).body(response);
	}

	@GetMapping
	public ResponseEntity<PageResponseDto<MotorcycleResponseDto>> findAll(
			@RequestParam(defaultValue = "0") @Min(0) int page
	) {
		return ResponseEntity.ok(motorcycleService.findAll(createPageable(page)));
	}

	@GetMapping("/{id}")
	public ResponseEntity<MotorcycleResponseDto> findById(@Positive @PathVariable Long id) {
		return ResponseEntity.ok(motorcycleService.findById(id));
	}

	@GetMapping("/by-brand")
	public ResponseEntity<PageResponseDto<MotorcycleResponseDto>> findByBrand(
			@NotBlank @RequestParam String brand,
			@RequestParam(defaultValue = "0") @Min(0) int page
	) {
		return ResponseEntity.ok(motorcycleService.findByBrand(brand, createPageable(page)));
	}

	@GetMapping("/by-model")
	public ResponseEntity<PageResponseDto<MotorcycleResponseDto>> findByModel(
			@NotBlank @RequestParam String model,
			@RequestParam(defaultValue = "0") @Min(0) int page
	) {
		return ResponseEntity.ok(motorcycleService.findByModel(model, createPageable(page)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<MotorcycleResponseDto> update(
			@Positive @PathVariable Long id,
			@Valid @RequestBody MotorcycleRequestDto request
	) {
		return ResponseEntity.ok(motorcycleService.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@Positive @PathVariable Long id) {
		motorcycleService.delete(id);
		return ResponseEntity.noContent().build();
	}

	private Pageable createPageable(int page) {
		Sort sort = Sort.by(
				Sort.Order.asc("model"),
				Sort.Order.desc("modelYear")
		);
		return PageRequest.of(page, PAGE_SIZE, sort);
	}
}
