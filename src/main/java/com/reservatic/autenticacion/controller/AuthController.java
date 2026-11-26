package com.reservatic.autenticacion.controller;

import com.reservatic.autenticacion.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Servicio web de autenticación.
 *   POST /api/auth/registro  -> crea una cuenta
 *   POST /api/auth/login     -> inicia sesión
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    /** Cuerpo de la petición: usuario y contraseña. */
    public record Credenciales(String usuario, String contrasena) {}

    /** Cuerpo de la respuesta: un mensaje. */
    public record Mensaje(String mensaje) {}

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Registro: 201 si se crea, 400 si los datos no son válidos, 409 si el usuario ya existe
    @PostMapping("/registro")
    public ResponseEntity<Mensaje> registro(@RequestBody Credenciales datos) {
        String usuario = authService.normalizar(datos.usuario());

        String error = authService.validarRegistro(usuario, datos.contrasena());
        if (error != null) {
            return ResponseEntity.badRequest().body(new Mensaje(error));
        }
        if (authService.existe(usuario)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new Mensaje("El usuario ya está registrado."));
        }

        authService.registrar(usuario, datos.contrasena());
        return ResponseEntity.status(HttpStatus.CREATED).body(new Mensaje("Usuario registrado correctamente."));
    }

    // Login: 200 si es correcto, 401 si no. El mensaje no revela si falló el usuario o la contraseña.
    @PostMapping("/login")
    public ResponseEntity<Mensaje> login(@RequestBody Credenciales datos) {
        String usuario = authService.normalizar(datos.usuario());

        if (authService.autenticar(usuario, datos.contrasena())) {
            return ResponseEntity.ok(new Mensaje("Autenticación satisfactoria."));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new Mensaje("Error en la autenticación."));
    }
}
