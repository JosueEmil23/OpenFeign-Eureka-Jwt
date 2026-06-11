package com.cibertec.pedidoservice.service;

import java.util.List;

import com.cibertec.pedidoservice.model.Pedido;

public interface PedidoService {

	List<Pedido> listar();

    Pedido buscarPorId(Long id);

    Pedido registrar(Pedido pedido);

    Pedido actualizar(Long id, Pedido pedido);

    void eliminar(Long id);
}
