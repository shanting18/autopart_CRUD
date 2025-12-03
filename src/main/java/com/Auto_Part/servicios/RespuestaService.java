package com.Auto_Part.servicios;
import com.Auto_Part.modelo.Respuesta;
import com.Auto_Part.repositorios.RespuestaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class RespuestaService {

    @Autowired
    private RespuestaRepository repository;

    public RespuestaService(RespuestaRepository repository) {
        this.repository = repository;
    }

    public Respuesta crear(Respuesta respuesta) {

        return repository.save(respuesta);
    }

    public ArrayList<Respuesta> Lista() {

        return (ArrayList<Respuesta>) repository.findAll();
    }

    public Optional<Respuesta> buscarPorId(Long id){

        return repository.findById(id);
    }

    public Respuesta Actualizar(Respuesta respuesta, Long id){

        Respuesta respuesta1 = repository.findById(id).get();
        respuesta1.setRespuesta(respuesta.getRespuesta());

        return repository.save(respuesta1);
    }

    public void eliminar(Long id) {

        repository.deleteById(id);
    }
}
