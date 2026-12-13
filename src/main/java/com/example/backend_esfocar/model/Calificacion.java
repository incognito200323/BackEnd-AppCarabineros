package com.example.backend_esfocar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "calificaciones")
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String rutUsuario;

    @Column(nullable = false)
    private String asignatura;

    @Column(nullable = false)
    private String evaluacion;

    @Column(nullable = false)
    private Double nota;

    @Column(nullable = false)
    private String fecha;

    public Calificacion() {
    }

    public Calificacion(String rutUsuario, String asignatura, String evaluacion, Double nota, String fecha) {
        this.rutUsuario = rutUsuario;
        this.asignatura = asignatura;
        this.evaluacion = evaluacion;
        this.nota = nota;
        this.fecha = fecha;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getRutUsuario() { return rutUsuario; }
    public void setRutUsuario(String rutUsuario) { this.rutUsuario = rutUsuario; }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public String getEvaluacion() { return evaluacion; }
    public void setEvaluacion(String evaluacion) { this.evaluacion = evaluacion; }

    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}