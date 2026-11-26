package com.reservatic.autenticacion.service;

import com.reservatic.autenticacion.model.Cuenta;
import com.reservatic.autenticacion.repository.CuentaRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.regex.Pattern;

/** Lógica de negocio del registro y el inicio de sesión. */
@Service
public class AuthService {

    // Usuario: 3 a 30 caracteres entre letras, números, punto, guion y guion bajo
    private static final Pattern PATRON_USUARIO = Pattern.compile("^[A-Za-z0-9._-]{3,30}$");
    private static final int LONGITUD_MINIMA_CONTRASENA = 6;

    private final CuentaRepository cuentaRepository;
    // BCrypt cifra la contraseña de forma que no se puede revertir
    private final BCryptPasswordEncoder codificador = new BCryptPasswordEncoder();

    public AuthService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    /** Normaliza el usuario: sin espacios y en minúsculas, para que "Ana" y "ana" sean la misma cuenta. */
    public String normalizar(String usuario) {
        return usuario == null ? "" : usuario.trim().toLowerCase();
    }

    /** Valida los datos del registro. Devuelve el mensaje de error o null si todo está bien. */
    public String validarRegistro(String usuario, String contrasena) {
        if (!PATRON_USUARIO.matcher(usuario).matches()) {
            return "El usuario debe tener de 3 a 30 caracteres: letras, números, punto, guion o guion bajo.";
        }
        if (contrasena == null || contrasena.length() < LONGITUD_MINIMA_CONTRASENA) {
            return "La contraseña debe tener al menos " + LONGITUD_MINIMA_CONTRASENA + " caracteres.";
        }
        return null;
    }

    public boolean existe(String usuario) {
        return cuentaRepository.existsByUsuario(usuario);
    }

    /** Guarda una cuenta nueva con la contraseña cifrada. */
    public void registrar(String usuario, String contrasena) {
        Cuenta cuenta = new Cuenta();
        cuenta.setUsuario(usuario);
        cuenta.setContrasenaHash(codificador.encode(contrasena));
        cuentaRepository.save(cuenta);
    }

    /** Comprueba usuario y contraseña. Devuelve true solo si ambos son correctos. */
    public boolean autenticar(String usuario, String contrasena) {
        if (contrasena == null) {
            return false;
        }
        Optional<Cuenta> cuenta = cuentaRepository.findByUsuario(usuario);
        // Se compara la contraseña escrita contra el hash guardado
        return cuenta.isPresent() && codificador.matches(contrasena, cuenta.get().getContrasenaHash());
    }
}
