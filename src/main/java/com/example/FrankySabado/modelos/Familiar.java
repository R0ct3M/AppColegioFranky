package com.example.FrankySabado.modelos;

import com.example.FrankySabado.ayudas.Parentesco;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "familiares")
public class Familiar {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "parentesco", nullable = false)
    private Parentesco parentesco;

    @Column(name = "telefono", nullable = false, unique = false)
    private String telefono;

    @Column(name = "direccion", nullable = false, unique = false)
    private String direccion;

    @OneToOne
    @JoinColumn(name = "fk_usuario",referencedColumnName = "id", nullable = false)
    @JsonManagedReference(value = "relacionfamiliarusuario")
    private Usuario usuario;

    public Familiar() {
    }

    public Familiar(Integer id, Parentesco parentesco, String telefono, String direccion) {
        this.id = id;
        this.parentesco = parentesco;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Parentesco getParentesco() {
        return parentesco;
    }

    public void setParentesco(Parentesco parentesco) {
        this.parentesco = parentesco;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
