package com.Auto_Part.controlador;
import com.Auto_Part.modelo.OrdenPedido;
import com.Auto_Part.servicios.OrdenPedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/ordenpedido")
public class OrdenPedidoController {

    OrdenPedidoService service;

    @Autowired
    public OrdenPedidoController(OrdenPedidoService service) {
        this.service = service;
    }

    @PostMapping
    public OrdenPedido CrearPedido(@RequestBody OrdenPedido ordenPedido){
        return service.crear(ordenPedido);
    }

    @GetMapping
    public ArrayList<OrdenPedido> lista(){
        return  service.Lista();
    }

    @GetMapping("/{id}")
    public Optional<OrdenPedido> buscarPorId(@PathVariable Long id){
        return  service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public OrdenPedido actualizar(@RequestBody OrdenPedido ordenPedido, @PathVariable Long id){
        return service.Actualizar(ordenPedido, id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
