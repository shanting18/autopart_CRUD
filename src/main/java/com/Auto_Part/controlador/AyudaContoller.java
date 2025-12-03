package com.Auto_Part.controlador;

import com.Auto_Part.modelo.Ayuda;
import com.Auto_Part.servicios.AyudaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/ayuda")
public class AyudaContoller {

    private AyudaService service;

    @Autowired
    public AyudaContoller(AyudaService service) {
        this.service = service;
    }

    @PostMapping
    public Ayuda CrearAyuda(@RequestBody Ayuda ayuda){
        return service.crear(ayuda);
    }

    @GetMapping
    public ArrayList<Ayuda> lista_Ayuda(){
        return  service.Lista();
    }

    @GetMapping("/{id}")
    public Optional<Ayuda> buscarPorId(@PathVariable Long id){
        return  service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Ayuda actualizar(@RequestBody Ayuda ayuda, @PathVariable Long id){
        return service.Actualizar(ayuda, id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

}
