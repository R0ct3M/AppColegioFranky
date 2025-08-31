package com.example.FrankySabado.modelos;

import com.example.FrankySabado.ayudas.Semestre;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column (name = "programa", nullable = false)
    private String programa;

    @Enumerated (EnumType.STRING)
    @Column (name = "semestre", nullable = false)
    private Semestre semestre;

    @Column(name = "promedio", nullable = false)
    private Double promedio;

    @Column(name = "fechaNacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    //Relacionandome con 1 Usuario
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "relacionestudianteusuario")
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id")
    private Usuario usuario;

    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "relacionestudianteasistencia")
    private List<Asistencia> asistencias = new ArrayList<>() ;

    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "relacionestudiantenota")
    private List<Nota> notas = new ArrayList<>();

    public Estudiante() {
    }

    public Estudiante(Integer id, String programa, Semestre semestre, Double promedio, LocalDate fechaNacimiento) {
        this.id = id;
        this.programa = programa;
        this.semestre = semestre;
        this.promedio = promedio;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Integer getId() {return id;}

    public void setId(Integer id) {this.id = id;}

    public String getPrograma() { return programa; }

    public void setPrograma(String programa) { this.programa = programa;}

    public Semestre getSemestre() { return semestre; }

    public void setSemestre(Semestre semestre) { this.semestre = semestre;}

    public Double getPromedio() {
        return promedio;
    }

    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }

    public Usuario getUsuario() {return usuario;}

    public void setUsuario(Usuario usuario) {this.usuario = usuario;}

    public List<Asistencia> getAsistencias() {return asistencias;}

    public void setAsistencias(List<Asistencia> asistencias) {this.asistencias = asistencias;}

    public List<Nota> getNotas() {return notas;}

    public void setNotas(List<Nota> notas) {this.notas = notas;}

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}
