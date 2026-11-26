package com.reservatic.autenticacion.repository;

import com.reservatic.autenticacion.model.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Acceso a datos de las cuentas. Spring genera la implementación a partir de los nombres de los métodos. */
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    // Busca una cuenta por su nombre de usuario
    Optional<Cuenta> findByUsuario(String usuario);

    // Indica si ya existe una cuenta con ese usuario
    boolean existsByUsuario(String usuario);
}
