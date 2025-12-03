package com.Auto_Part.controlador;
import com.Auto_Part.modelo.Respuesta;
import com.Auto_Part.servicios.RespuestaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/respuesta")
public class RespuestaController {

    RespuestaService service;

    @Autowired

    public RespuestaController(RespuestaService service) {
        this.service = service;
    }

    @PostMapping
    public Respuesta Crear(@RequestBody Respuesta respuesta){
        return service.crear(respuesta);
    }

    @GetMapping
    public ArrayList<Respuesta> lista(){
        return  service.Lista();
    }

    @GetMapping("/{id}")
    public Optional<Respuesta> buscarPorId(@PathVariable Long id){
        return  service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Respuesta actualizar(@RequestBody Respuesta respuesta, @PathVariable Long id){
        return service.Actualizar(respuesta, id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
