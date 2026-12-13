package com.example.backend_esfocar.controller;

import com.example.backend_esfocar.model.Calificacion;
import com.example.backend_esfocar.service.CalificacionService;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/calificaciones")
public class CalificacionController {

    private final CalificacionService calificacionService;

    public CalificacionController(CalificacionService calificacionService) {
        this.calificacionService = calificacionService;
    }

    @GetMapping("/{rut}")
    public List<Calificacion> listarPorRut(@PathVariable String rut) {
        return calificacionService.listarPorRut(rut);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Calificacion calificacion) {
        if (calificacion.getRutUsuario() == null || calificacion.getRutUsuario().isBlank()
                || calificacion.getAsignatura() == null || calificacion.getAsignatura().isBlank()
                || calificacion.getEvaluacion() == null || calificacion.getEvaluacion().isBlank()
                || calificacion.getNota() == null) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Faltan datos obligatorios de la calificación"));
        }

        Calificacion guardada = calificacionService.crear(calificacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }
}