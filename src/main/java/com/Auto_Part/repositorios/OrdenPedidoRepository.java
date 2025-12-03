package com.Auto_Part.repositorios;

import com.Auto_Part.modelo.OrdenPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenPedidoRepository extends JpaRepository<OrdenPedido, Long> {
}
