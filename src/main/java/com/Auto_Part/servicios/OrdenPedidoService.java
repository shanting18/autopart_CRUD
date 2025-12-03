package com.Auto_Part.servicios;

import com.Auto_Part.modelo.OrdenPedido;
import com.Auto_Part.repositorios.OrdenPedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class OrdenPedidoService {

    @Autowired
    private OrdenPedidoRepository repository;

    public OrdenPedidoService(OrdenPedidoRepository repository) {
        this.repository = repository;
    }

    public OrdenPedido crear(OrdenPedido ordenPedido) {

        return repository.save(ordenPedido);
    }

    public ArrayList<OrdenPedido> Lista() {

        return (ArrayList<OrdenPedido>) repository.findAll();
    }

    public Optional<OrdenPedido> buscarPorId(Long id){

        return repository.findById(id);
    }

    public OrdenPedido Actualizar(OrdenPedido ordenPedido, Long id){

        OrdenPedido pedido = repository.findById(id).get();
        pedido.setEstado(ordenPedido.getEstado());
        pedido.setTotal(ordenPedido.getTotal());
        pedido.setFecha(ordenPedido.getFecha());

        return repository.save(pedido);
    }

    public void eliminar(Long id) {

        repository.deleteById(id);
    }

}
