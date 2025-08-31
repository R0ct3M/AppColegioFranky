package com.example.FrankySabado;

import com.example.FrankySabado.ayudas.Departamentos;
import com.example.FrankySabado.ayudas.Especialidad;
import com.example.FrankySabado.ayudas.NivelAcademico;
import com.example.FrankySabado.modelos.Usuario;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "docentes")
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "especialidad", nullable = false)
    @NotNull(message = "LA especialidad es obligatoria")
    private Especialidad especialidad;

    @Enumerated(EnumType.STRING)
    @Column(name = "nivelAcademico", nullable = false)
    @NotNull(message = "El nivel académico es obligatorio")
    private NivelAcademico nivelAcademico;

    @Enumerated(EnumType.STRING)
    @Column(name = "departamento", nullable = false)
    @NotNull(message = "El departamento es obligatorio")
    private Departamentos departamento;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id", nullable = false, unique = true)
    @JsonManagedReference(value = "relaciondocenteusuario")
    private Usuario usuario;

    public Docente() {}

    public Docente(Long id, Especialidad especialidad, NivelAcademico nivelAcademico, Departamentos departamento, Usuario usuario) {
        this.id = id;
        this.especialidad = especialidad;
        this.nivelAcademico = nivelAcademico;
        this.departamento = departamento;
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public NivelAcademico getNivelAcademico() {
        return nivelAcademico;
    }

    public void setNivelAcademico(NivelAcademico nivelAcademico) {
        this.nivelAcademico = nivelAcademico;
    }

    public Departamentos getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamentos departamento) {
        this.departamento = departamento;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
