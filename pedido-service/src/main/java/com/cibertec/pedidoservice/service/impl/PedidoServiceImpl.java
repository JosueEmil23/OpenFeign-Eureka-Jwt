package com.cibertec.pedidoservice.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cibertec.pedidoservice.client.ProductoClient;
import com.cibertec.pedidoservice.client.ProductoResponse;
import com.cibertec.pedidoservice.model.Pedido;
import com.cibertec.pedidoservice.producer.PedidoProducer;
import com.cibertec.pedidoservice.repository.PedidoRepository;
import com.cibertec.pedidoservice.service.PedidoService;

@Service
public class PedidoServiceImpl implements PedidoService {

	private final PedidoRepository repository;
    private final ProductoClient productoClient;
    private final PedidoProducer pedidoProducer;

    public PedidoServiceImpl(PedidoRepository repository,
    						 ProductoClient productoClient,
    						 PedidoProducer pedidoProducer) {
        this.repository = repository;
        this.productoClient = productoClient;
        this.pedidoProducer = pedidoProducer;
    }

    @Override
    public List<Pedido> listar() {
        return repository.findAll();
    }

    @Override
    public Pedido buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    }

    // Con Feign Sincrono y RabbitMQ Asincrono
    
    @Override
    public Pedido registrar(Pedido pedido) {
    	ProductoResponse producto = productoClient.buscarPorId(pedido.getProductoId());

        Double total = producto.getPrecio() * pedido.getCantidad();
        pedido.setTotal(total);

        Pedido pedidoGuardado = repository.save(pedido);

        pedidoProducer.enviarMensaje(
                "Se registró el pedido ID: " + pedidoGuardado.getId()
        );

        return pedidoGuardado;
    }
    
    
	/*
	 * // Con RabbitMQ Asincrono
	 * 
	 * @Override public Pedido registrar(Pedido pedido) {
	 * 
	 * pedido.setTotal(0.0);
	 * 
	 * Pedido pedidoGuardado = repository.save(pedido);
	 * 
	 * pedidoProducer.enviarMensaje( "Se registró el pedido ID: " +
	 * pedidoGuardado.getId() );
	 * 
	 * return pedidoGuardado; }
	 */

    @Override
    public Pedido actualizar(Long id, Pedido pedido) {
        Pedido actual = buscarPorId(id);

        ProductoResponse producto = productoClient.buscarPorId(pedido.getProductoId());

        actual.setProductoId(pedido.getProductoId());
        actual.setCantidad(pedido.getCantidad());
        actual.setTotal(producto.getPrecio() * pedido.getCantidad());

        return repository.save(actual);
    }

    @Override
    public void eliminar(Long id) {
        Pedido pedido = buscarPorId(id);
        repository.delete(pedido);
    }
}
