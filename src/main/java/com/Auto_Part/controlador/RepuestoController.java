package com.Auto_Part.controlador;
import com.Auto_Part.modelo.Repuesto;
import com.Auto_Part.servicios.RepuestoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/repuesto")
public class RepuestoController {

    RepuestoService service;

    @Autowired

    public RepuestoController(RepuestoService service) {
        this.service = service;
    }

    // mediante cada metodo se realiza su respectivo proceso CRUD haciendo llamdoos a la base de datos
    @PostMapping
    public Repuesto Crear(@RequestBody Repuesto repuesto){
        return service.crear(repuesto);
    }

    @GetMapping
    public ArrayList<Repuesto> lista(){
        return  service.Lista();
    }

    @GetMapping("/{id}")
    public Optional<Repuesto> buscarPorId(@PathVariable Long id){
        return  service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Repuesto actualizar(@RequestBody Repuesto repuesto, @PathVariable Long id){
        return service.Actualizar(repuesto, id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
