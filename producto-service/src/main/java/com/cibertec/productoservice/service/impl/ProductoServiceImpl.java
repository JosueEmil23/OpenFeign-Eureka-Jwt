package com.cibertec.productoservice.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cibertec.productoservice.model.Producto;
import com.cibertec.productoservice.repository.ProductoRepository;
import com.cibertec.productoservice.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {

	private final ProductoRepository repository;

    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Producto> listar() {
        return repository.findAll();
    }

    @Override
    public Producto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Producto registrar(Producto producto) {
        return repository.save(producto);
    }

    @Override
    public Producto actualizar(Long id, Producto producto) {
        Producto actual = buscarPorId(id);

        actual.setNombre(producto.getNombre());
        actual.setPrecio(producto.getPrecio());
        actual.setStock(producto.getStock());

        return repository.save(actual);
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = buscarPorId(id);
        repository.delete(producto);
    }
}
