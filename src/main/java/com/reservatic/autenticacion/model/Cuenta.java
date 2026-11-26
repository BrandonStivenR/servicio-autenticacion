package com.reservatic.autenticacion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Entidad mapeada a la tabla cuentas. Nunca guarda la contraseña en texto plano, solo su hash. */
@Entity
@Table(name = "cuentas")
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El usuario es único: no puede haber dos cuentas iguales
    @Column(nullable = false, unique = true, length = 30)
    private String usuario;

    // Contraseña cifrada con BCrypt
    @Column(name = "contrasena_hash", nullable = false)
    private String contrasenaHash;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getContrasenaHash() { return contrasenaHash; }
    public void setContrasenaHash(String contrasenaHash) { this.contrasenaHash = contrasenaHash; }
}
