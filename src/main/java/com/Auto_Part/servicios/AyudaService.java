package com.Auto_Part.servicios;

import com.Auto_Part.modelo.Ayuda;
import com.Auto_Part.repositorios.AyudaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class AyudaService {

    @Autowired
    private AyudaRepository repository;

    public AyudaService(AyudaRepository repository) {
        this.repository = repository;
    }

    public Ayuda crear(Ayuda ayuda) {

        return repository.save(ayuda);
    }

    public ArrayList<Ayuda> Lista() {

        return (ArrayList<Ayuda>) repository.findAll();
    }

    public Optional<Ayuda> buscarPorId(Long id){

        return repository.findById(id);
    }

    public Ayuda Actualizar(Ayuda ayuda, Long id){

       Ayuda ayuda1 = repository.findById(id).get();
       ayuda1.setPregunta(ayuda.getPregunta());

        return repository.save(ayuda1);
    }

    public void eliminar(Long id) {

        repository.deleteById(id);
    }

}
