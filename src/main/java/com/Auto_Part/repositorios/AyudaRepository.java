package com.Auto_Part.repositorios;

import com.Auto_Part.modelo.Ayuda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AyudaRepository extends JpaRepository<Ayuda, Long> {
// aqui nos conectamos a la base de datos mediante jpa-hibernet
}
