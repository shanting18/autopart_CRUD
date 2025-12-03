package com.Auto_Part.servicios;
import com.Auto_Part.modelo.Repuesto;
import com.Auto_Part.repositorios.RepuestoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class RepuestoService {

    @Autowired
    private RepuestoRepository repository;

    public RepuestoService(RepuestoRepository repository) {
        this.repository = repository;
    }

    public Repuesto crear(Repuesto repuesto) {

        return repository.save(repuesto);
    }

    public ArrayList<Repuesto> Lista() {

        return (ArrayList<Repuesto>) repository.findAll();
    }

    public Optional<Repuesto> buscarPorId(Long id){

        return repository.findById(id);
    }

    public Repuesto Actualizar(Repuesto repuesto, Long id){

        Repuesto repuesto1 = repository.findById(id).get();
        repuesto1.setNombre(repuesto.getNombre());
        repuesto1.setPrecio(repuesto.getPrecio());
        repuesto1.setMarca(repuesto.getMarca());
        repuesto1.setModelo(repuesto.getModelo());
        repuesto1.setDescripcion(repuesto.getDescripcion());
        repuesto1.setCategoria(repuesto.getCategoria());

        return repository.save(repuesto1);
    }

    public void eliminar(Long id) {

        repository.deleteById(id);
    }
}
