package com.motorcycle.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.motorcycle.entities.Motorcycle;

public interface MotorcycleRepository extends JpaRepository<Motorcycle, Long> {

	boolean existsByBrandIdAndModelIgnoreCaseAndVersionIgnoreCaseAndModelYear(
			Long brandId,
			String model,
			String version,
			Integer modelYear
	);

	boolean existsByBrandIdAndModelIgnoreCaseAndVersionIgnoreCaseAndModelYearAndIdNot(
			Long brandId,
			String model,
			String version,
			Integer modelYear,
			Long id
	);

	@Query(value = """
			SELECT m
			FROM Motorcycle m
			JOIN FETCH m.brand b
			WHERE LOWER(b.name) = LOWER(:brandName)
			""", countQuery = """
			SELECT COUNT(m)
			FROM Motorcycle m
			JOIN m.brand b
			WHERE LOWER(b.name) = LOWER(:brandName)
			""")
	Page<Motorcycle> findAllByBrandName(@Param("brandName") String brandName, Pageable pageable);

	@Query(value = """
			SELECT m
			FROM Motorcycle m
			JOIN FETCH m.brand
			WHERE LOWER(m.model) LIKE LOWER(CONCAT('%', :model, '%'))
			""", countQuery = """
			SELECT COUNT(m)
			FROM Motorcycle m
			WHERE LOWER(m.model) LIKE LOWER(CONCAT('%', :model, '%'))
			""")
	Page<Motorcycle> findAllByModelContaining(@Param("model") String model, Pageable pageable);

	@Query(value = """
			SELECT m
			FROM Motorcycle m
			JOIN FETCH m.brand
			""", countQuery = """
			SELECT COUNT(m)
			FROM Motorcycle m
			""")
	Page<Motorcycle> findAllWithBrand(Pageable pageable);
}
