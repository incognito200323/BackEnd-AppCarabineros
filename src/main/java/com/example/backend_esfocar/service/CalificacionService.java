package com.example.backend_esfocar.service;

import com.example.backend_esfocar.model.Calificacion;
import com.example.backend_esfocar.repository.CalificacionRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CalificacionService {

    private final CalificacionRepository calificacionRepository;

    public CalificacionService(CalificacionRepository calificacionRepository) {
        this.calificacionRepository = calificacionRepository;
    }

    public List<Calificacion> listarPorRut(String rutUsuario) {
        return calificacionRepository.findByRutUsuarioOrderByIdDesc(rutUsuario.trim());
    }

    public Calificacion crear(Calificacion calificacion) {
        calificacion.setRutUsuario(calificacion.getRutUsuario().trim());
        calificacion.setAsignatura(calificacion.getAsignatura().trim());
        calificacion.setEvaluacion(calificacion.getEvaluacion().trim());
        calificacion.setFecha(calificacion.getFecha().trim());
        return calificacionRepository.save(calificacion);
    }
}