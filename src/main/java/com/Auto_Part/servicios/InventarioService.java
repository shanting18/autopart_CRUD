package com.Auto_Part.servicios;

import com.Auto_Part.modelo.Inventario;
import com.Auto_Part.repositorios.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository repository;

    public InventarioService(InventarioRepository repository) {
        this.repository = repository;
    }

    public Inventario crear(Inventario inventario) {

        return repository.save(inventario);
    }

    public ArrayList<Inventario> Lista() {

        return (ArrayList<Inventario>) repository.findAll();
    }

    public Optional<Inventario> buscarPorId(Long id){

        return repository.findById(id);
    }

    public Inventario Actualizar(Inventario inventario, Long id){

        Inventario inventario1 = repository.findById(id).get();
        inventario1.setNombreRepuesto(inventario.getNombreRepuesto());
        inventario1.setCantidad(inventario.getCantidad());
        inventario1.setUltimaActualizacion(inventario.getUltimaActualizacion());

        return repository.save(inventario1);
    }

    public void eliminar(Long id) {

        repository.deleteById(id);
    }
}
