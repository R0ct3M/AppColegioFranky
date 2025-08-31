package com.example.FrankySabado.modelos;

import com.example.FrankySabado.Docente;
import com.example.FrankySabado.Empresario;
import com.example.FrankySabado.ayudas.Estados;
import com.example.FrankySabado.ayudas.Roles;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", length = 50, nullable = false, unique = false)
    private String nombre;

    @Column(name = "correo", length = 50, nullable = false, unique = true)
    private String correo;

    @Column(name = "contraseña", length = 10, nullable = false, unique = false)
    private String contraseña;

    @Column(name = "rol", nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private Roles rol;

    @Column(name = "estado", nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private Estados estado;


    //RELACIONANDOME CON 1 ESTUDIANTE
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonBackReference(value = "relacionestudianteusuario")
    private Estudiante estudiante;

    //RELACION CON 1 FAMILIAR
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonBackReference(value = "relacionfamiliarusuario")
    private Familiar familiar;

    //RELACION CON UN DOCENTE
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonBackReference(value = "relaciondocenteusuario")
    private Docente docente;

    //RELACION CON UN EMPRESARIO
    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonBackReference(value = "relacionempresariousuario")
    private Empresario empresario;

    public Usuario() {}

    public Usuario(Integer id, String nombre, String correo, String contraseña, Roles rol, Estados estado, Estudiante estudiante,
                   Familiar familiar, Docente docente, Empresario empresario) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.rol = rol;
        this.estado = estado;
        this.estudiante = estudiante;
        this.familiar = familiar;
        this.docente = docente;
        this.empresario = empresario;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public Roles getRol() {
        return rol;
    }

    public void setRol(Roles rol) {
        this.rol = rol;
    }

    public Estados getEstado() {
        return estado;
    }

    public void setEstado(Estados estado) {
        this.estado = estado;
    }

    public Estudiante getEstudiante() {return estudiante;}

    public void setEstudiante(Estudiante estudiante) {this.estudiante = estudiante;}

    public Familiar getFamiliar() {return familiar;}

    public void setFamiliar(Familiar familiar) {this.familiar = familiar;}

    public Docente getDocente() {return docente;}

    public void setDocente(Docente docente) {this.docente = docente;}

    public Empresario getEmpresario() {return empresario;}

    public void setEmpresario(Empresario empresario) {this.empresario = empresario;}
}
