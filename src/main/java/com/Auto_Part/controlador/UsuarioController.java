package com.Auto_Part.controlador;
import com.Auto_Part.modelo.Usuario;
import com.Auto_Part.servicios.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    UsuarioService service;

    @Autowired

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public Usuario Crear(@RequestBody Usuario usuario){
        return service.crear(usuario);
    }

    @GetMapping
    public ArrayList<Usuario> lista(){
        return  service.Lista();
    }

    @GetMapping("/{id}")
    public Optional<Usuario> buscarPorId(@PathVariable Long id){
        return  service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@RequestBody Usuario usuario, @PathVariable Long id){
        return service.Actualizar(usuario, id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
