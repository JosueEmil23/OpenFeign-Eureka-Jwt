package com.cibertec.authservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.authservice.model.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
	
	Optional<Empleado> findByUsername(String username);
}
