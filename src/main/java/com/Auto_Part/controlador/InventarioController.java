package com.Auto_Part.controlador;
import com.Auto_Part.modelo.Inventario;
import com.Auto_Part.servicios.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/inventario")
public class InventarioController {

    private InventarioService service;

    @Autowired
    public InventarioController(InventarioService service) {
        this.service = service;
    }

    @PostMapping
    public Inventario crearInventario(@RequestBody Inventario inventario){
        return service.crear(inventario);
    }

    @GetMapping
    public ArrayList<Inventario> lista(){
        return  service.Lista();
    }

    @GetMapping("/{id}")
    public Optional<Inventario> buscarPorId(@PathVariable Long id){
        return  service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Inventario actualizar(@RequestBody Inventario inventario, @PathVariable Long id){
        return service.Actualizar(inventario, id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
