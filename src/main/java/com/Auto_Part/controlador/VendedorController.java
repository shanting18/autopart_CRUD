package com.Auto_Part.controlador;
import com.Auto_Part.modelo.Vendedor;
import com.Auto_Part.servicios.VendedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/vendedor")
public class VendedorController {

    VendedorService service;

    @Autowired

    public VendedorController(VendedorService service) {
        this.service = service;
    }

    @PostMapping
    public Vendedor Crear(@RequestBody Vendedor vendedor){
        return service.crear(vendedor);
    }

    @GetMapping
    public ArrayList<Vendedor> lista(){
        return  service.Lista();
    }

    @GetMapping("/{id}")
    public Optional<Vendedor> buscarPorId(@PathVariable Long id){
        return  service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Vendedor actualizar(@RequestBody Vendedor vendedor, @PathVariable Long id){
        return service.Actualizar(vendedor, id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
