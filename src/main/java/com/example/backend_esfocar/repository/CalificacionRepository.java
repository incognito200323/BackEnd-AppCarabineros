package com.example.backend_esfocar.repository;

import com.example.backend_esfocar.model.Calificacion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalificacionRepository extends JpaRepository<Calificacion, Integer> {
    List<Calificacion> findByRutUsuarioOrderByIdDesc(String rutUsuario);
}