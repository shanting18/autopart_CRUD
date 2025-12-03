package com.Auto_Part.servicios;
import com.Auto_Part.modelo.Vendedor;
import com.Auto_Part.repositorios.VendedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class VendedorService {

    @Autowired
    private VendedorRepository repository;

    public VendedorService(VendedorRepository repository) {
        this.repository = repository;
    }

    public Vendedor crear(Vendedor vendedor) {

        return repository.save(vendedor);
    }

    public ArrayList<Vendedor> Lista() {

        return (ArrayList<Vendedor>) repository.findAll();
    }

    public Optional<Vendedor> buscarPorId(Long id){

        return repository.findById(id);
    }

    public Vendedor Actualizar(Vendedor vendedor, Long id){

        Vendedor vendedor1 = repository.findById(id).get();
        vendedor1.setNombre_tienda(vendedor.getNombre_tienda());
        vendedor1.setDescripcion(vendedor.getDescripcion());
        vendedor1.setFecha_registro(vendedor.getFecha_registro());
        vendedor1.setDescripcion(vendedor.getDescripcion());

        return repository.save(vendedor1);
    }

    public void eliminar(Long id) {

        repository.deleteById(id);
    }
}
