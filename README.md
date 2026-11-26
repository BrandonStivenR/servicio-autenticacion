# Servicio web de registro e inicio de sesión (GA7-220501096-AA5-EV01)

Servicio REST hecho con **Spring Boot 4 y Java 21**. Recibe un usuario y una contraseña:
si la autenticación es correcta responde un mensaje de éxito; si no, un error.

## Ejecutar
```bash
./mvnw spring-boot:run        # en Windows: mvnw.cmd spring-boot:run
```
Queda en `http://localhost:8082`. Usa una base H2 en archivo (`./data`), sin instalar nada.
(Si el proyecto no trae `mvnw`, abrirlo en VS Code o IntelliJ y ejecutar `ServicioAutenticacionApplication`.)

## Endpoints
| Método | Ruta | Cuerpo | Respuestas |
|---|---|---|---|
| POST | `/api/auth/registro` | `{"usuario":"...","contrasena":"..."}` | 201 registrado · 400 datos inválidos · 409 usuario repetido |
| POST | `/api/auth/login` | `{"usuario":"...","contrasena":"..."}` | 200 "Autenticación satisfactoria." · 401 "Error en la autenticación." |

Reglas: usuario de 3 a 30 caracteres (letras, números, `.`, `-`, `_`); contraseña de mínimo 6 caracteres.
Las contraseñas se guardan cifradas con BCrypt, nunca en texto plano.

## Probar (PowerShell)
```powershell
curl.exe -X POST http://localhost:8082/api/auth/registro -H "Content-Type: application/json" -d "{\"usuario\":\"brandon\",\"contrasena\":\"Clave123\"}"
curl.exe -X POST http://localhost:8082/api/auth/login -H "Content-Type: application/json" -d "{\"usuario\":\"brandon\",\"contrasena\":\"Clave123\"}"
curl.exe -X POST http://localhost:8082/api/auth/login -H "Content-Type: application/json" -d "{\"usuario\":\"brandon\",\"contrasena\":\"mala\"}"
```
También hay una colección de Postman en `postman/`.

## Estructura
`controller/` (rutas) · `service/` (reglas) · `repository/` (datos) · `model/` (entidad)

Aprendiz: Brandon Stiven Robles Lozada – Ficha 3336092
