package com.Auto_Part.servicios;
import com.Auto_Part.modelo.Usuario;
import com.Auto_Part.repositorios.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    // estas funciones llaman al repositorio para pedir peticiones a la base de datos para almacenarlos y otras funciones
    public Usuario crear(Usuario usuario) {

        return repository.save(usuario);
    }

    public ArrayList<Usuario> Lista() {

        return (ArrayList<Usuario>) repository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id){

        return repository.findById(id);
    }

    public Usuario Actualizar(Usuario usuario, Long id){

        Usuario usuario1 = repository.findById(id).get();
        usuario1.setNombre(usuario.getNombre());
        usuario1.setCorreo(usuario.getCorreo());
        usuario1.setContrasena(usuario.getContrasena());
        usuario1.setTelefono(usuario.getTelefono());
        usuario1.setDireccion(usuario.getDireccion());

        return repository.save(usuario1);
    }

    public void eliminar(Long id) {

        repository.deleteById(id);
    }
}
