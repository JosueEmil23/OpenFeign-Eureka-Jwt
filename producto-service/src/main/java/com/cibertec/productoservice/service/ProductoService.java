package com.cibertec.productoservice.service;

import java.util.List;

import com.cibertec.productoservice.model.Producto;

public interface ProductoService {

	List<Producto> listar();

    Producto buscarPorId(Long id);

    Producto registrar(Producto producto);

    Producto actualizar(Long id, Producto producto);

    void eliminar(Long id);
}
