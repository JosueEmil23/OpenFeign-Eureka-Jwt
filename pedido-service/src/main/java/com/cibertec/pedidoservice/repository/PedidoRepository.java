package com.cibertec.pedidoservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.pedidoservice.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}
