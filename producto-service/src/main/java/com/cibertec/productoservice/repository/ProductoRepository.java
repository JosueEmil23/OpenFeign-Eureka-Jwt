package com.cibertec.productoservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.productoservice.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
