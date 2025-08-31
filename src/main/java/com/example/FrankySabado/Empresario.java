package com.example.FrankySabado;

import com.example.FrankySabado.ayudas.Departamentos;
import com.example.FrankySabado.ayudas.SectorEmpresa;
import com.example.FrankySabado.modelos.Usuario;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "empresarios")
public class Empresario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(name = "sectorEmpresa", nullable = false)
    @NotNull(message = "EL sector es obligatorio.")
    private SectorEmpresa sector;

    @Enumerated(EnumType.STRING)
    @Column(name = "departamento", nullable = false)
    @NotNull(message = "El departamento es obligatorio")
    private Departamentos departamento;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id", nullable = false, unique = true)
    @JsonManagedReference("relacionempresariousuario")
    private Usuario usuario;

    public Empresario() {}

    public Empresario(Long id, String nombre, SectorEmpresa sector, Departamentos departamento, Usuario usuario) {
        this.id = id;
        this.nombre = nombre;
        this.sector = sector;
        this.departamento = departamento;
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public SectorEmpresa getSector() {
        return sector;
    }

    public void setSector(SectorEmpresa sector) {
        this.sector = sector;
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
