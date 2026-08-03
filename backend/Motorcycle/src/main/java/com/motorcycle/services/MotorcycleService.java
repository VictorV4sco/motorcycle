package com.motorcycle.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.motorcycle.dtos.MotorcycleRequestDto;
import com.motorcycle.dtos.MotorcycleResponseDto;
import com.motorcycle.dtos.PageResponseDto;
import com.motorcycle.entities.Brand;
import com.motorcycle.entities.Motorcycle;
import com.motorcycle.mappers.MotorcycleMapper;
import com.motorcycle.repositories.BrandRepository;
import com.motorcycle.repositories.MotorcycleRepository;
import com.motorcycle.services.exceptions.MotorcycleAlreadyExistsException;
import com.motorcycle.services.exceptions.MotorcycleNotFoundException;

@Service
public class MotorcycleService {

	private final MotorcycleRepository motorcycleRepository;
	private final BrandRepository brandRepository;
	private final MotorcycleMapper motorcycleMapper;

	public MotorcycleService(
			MotorcycleRepository motorcycleRepository,
			BrandRepository brandRepository,
			MotorcycleMapper motorcycleMapper
	) {
		this.motorcycleRepository = motorcycleRepository;
		this.brandRepository = brandRepository;
		this.motorcycleMapper = motorcycleMapper;
	}

	@Transactional
	public MotorcycleResponseDto create(MotorcycleRequestDto request) {
		Brand brand = findOrCreateBrand(request.brandName());
		validateUniqueCatalogIdentity(request, brand, null);
		Motorcycle motorcycle = new Motorcycle(
				brand,
				request.model().trim(),
				request.version().trim(),
				request.modelYear(),
				request.segment()
		);
		updateEntity(motorcycle, request, brand);
		return motorcycleMapper.toResponseDto(motorcycleRepository.save(motorcycle));
	}

	@Transactional(readOnly = true)
	public MotorcycleResponseDto findById(Long id) {
		return motorcycleMapper.toResponseDto(findEntityById(id));
	}

	@Transactional(readOnly = true)
	public PageResponseDto<MotorcycleResponseDto> findAll(Pageable pageable) {
		return toPageResponse(motorcycleRepository.findAllWithBrand(pageable));
	}

	@Transactional(readOnly = true)
	public PageResponseDto<MotorcycleResponseDto> findByBrand(String brandName, Pageable pageable) {
		return toPageResponse(motorcycleRepository.findAllByBrandName(brandName.trim(), pageable));
	}

	@Transactional(readOnly = true)
	public PageResponseDto<MotorcycleResponseDto> findByModel(String model, Pageable pageable) {
		return toPageResponse(motorcycleRepository.findAllByModelContaining(model.trim(), pageable));
	}

	@Transactional
	public MotorcycleResponseDto update(Long id, MotorcycleRequestDto request) {
		Motorcycle motorcycle = findEntityById(id);
		Brand brand = findOrCreateBrand(request.brandName());
		validateUniqueCatalogIdentity(request, brand, id);
		updateEntity(motorcycle, request, brand);
		return motorcycleMapper.toResponseDto(motorcycleRepository.save(motorcycle));
	}

	@Transactional
	public void delete(Long id) {
		Motorcycle motorcycle = findEntityById(id);
		motorcycleRepository.delete(motorcycle);
	}

	private Motorcycle findEntityById(Long id) {
		return motorcycleRepository.findById(id)
				.orElseThrow(() -> new MotorcycleNotFoundException(id));
	}

	private Brand findOrCreateBrand(String brandName) {
		String normalizedName = brandName.trim();
		return brandRepository.findByNameIgnoreCase(normalizedName)
				.orElseGet(() -> brandRepository.save(new Brand(normalizedName)));
	}

	private void updateEntity(Motorcycle motorcycle, MotorcycleRequestDto request, Brand brand) {
		motorcycleMapper.updateEntity(request, motorcycle);
		motorcycle.setBrand(brand);
	}

	private void validateUniqueCatalogIdentity(
			MotorcycleRequestDto request,
			Brand brand,
			Long motorcycleId
	) {
		String model = request.model().trim();
		String version = request.version().trim();
		boolean exists = motorcycleId == null
				? motorcycleRepository.existsByBrandIdAndModelIgnoreCaseAndVersionIgnoreCaseAndModelYear(
						brand.getId(), model, version, request.modelYear()
				)
				: motorcycleRepository.existsByBrandIdAndModelIgnoreCaseAndVersionIgnoreCaseAndModelYearAndIdNot(
						brand.getId(), model, version, request.modelYear(), motorcycleId
				);

		if (exists) {
			throw new MotorcycleAlreadyExistsException(
					brand.getName(), model, version, request.modelYear()
			);
		}
	}

	private PageResponseDto<MotorcycleResponseDto> toPageResponse(Page<Motorcycle> motorcycles) {
		Page<MotorcycleResponseDto> responsePage = motorcycles.map(motorcycleMapper::toResponseDto);
		return new PageResponseDto<>(
				responsePage.getContent(),
				responsePage.getNumber(),
				responsePage.getSize(),
				responsePage.getTotalElements(),
				responsePage.getTotalPages(),
				responsePage.isFirst(),
				responsePage.isLast()
		);
	}
}
