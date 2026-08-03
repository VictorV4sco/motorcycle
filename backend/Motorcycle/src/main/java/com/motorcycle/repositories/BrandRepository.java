package com.motorcycle.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.motorcycle.entities.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {

	Optional<Brand> findByNameIgnoreCase(String name);
}
