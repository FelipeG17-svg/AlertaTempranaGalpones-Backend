# Alerta Temprana de Galpones - Backend

Microservicio REST (Spring Boot 4, Java 21, JPA, H2) de la app Android "Alerta Temprana de Galpones". Maneja galpones, mediciones y usuarios con roles.
Autor: Felipe Garrido · Duoc UC, sede Melipilla · DSY1105 sección 001D.

App móvil: https://github.com/FelipeG17-svg/AlertaTempranaGalpones

## Estructura
- `model`: entidades `Galpon`, `Medicion` y `Usuario`, y los enums `EstadoGalpon` y `Rol`.
- `repository`: `GalponRepository`, `MedicionRepository` y `UsuarioRepository` (Spring Data JPA).
- `dto`: objetos de entrada y salida de usuarios (registro, login, recuperación, perfil y respuesta sin contraseña).
- `controller`: `GalponController`, `MedicionController`, `AuthController` y `UsuarioController`.
- `config`: `SeguridadConfig` (BCrypt para guardar contraseñas) y `DatosIniciales` (datos de ejemplo al arrancar).

## Endpoints (puerto 8081)

### Galpones y mediciones
| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/galpones` | Lista los galpones |
| GET | `/api/galpones/{id}` | Obtiene un galpón (404 si no existe) |
| POST | `/api/galpones` | Crea un galpón (400 si los datos son inválidos) |
| PUT | `/api/galpones/{id}` | Actualiza un galpón |
| DELETE | `/api/galpones/{id}` | Borra un galpón (204) |
| GET | `/api/galpones/{id}/mediciones` | Historial de mediciones |
| POST | `/api/galpones/{id}/mediciones` | Registra una medición y actualiza el galpón |

El estado (NORMAL, ADVERTENCIA, CRITICO) se calcula solo: menos de 28 °C, de 28 a 32 °C, 32 °C o más.

### Usuarios y roles
| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/auth/registro` | Registra un usuario como OPERARIO (201; 409 si el correo ya existe) |
| POST | `/api/auth/login` | Inicia sesión (200; 401 si las credenciales son incorrectas) |
| POST | `/api/auth/recuperar` | Genera y devuelve una contraseña temporal (404 si no existe el correo) |
| GET | `/api/usuarios` | Lista usuarios (requiere encabezado `X-Usuario-Id` de un administrador; 403 si no) |
| GET | `/api/usuarios/{id}` | Obtiene un usuario |
| PUT | `/api/usuarios/{id}` | Actualiza nombre y, opcionalmente, contraseña |
| PUT | `/api/usuarios/{id}/rol?rol=X` | Cambia el rol (solo administrador, con `X-Usuario-Id`) |

Roles: `ADMINISTRADOR`, `SUPERVISOR`, `OPERARIO` y `VETERINARIO`. Las contraseñas se guardan con hash BCrypt y nunca se devuelven en las respuestas. Las validaciones usan Bean Validation (`@NotBlank`, `@Size`, `@Email`, `@Valid`).

Cuentas de ejemplo: `admin@galpones.cl` / `Admin123`, `supervisor@galpones.cl` / `Super123`, `operario@galpones.cl` / `Opera123` y `vet@galpones.cl` / `Vet12345`.

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA con Java 21.
2. Ejecutar `GalponesApplication`. Debe verse `Started GalponesApplication` en el puerto 8081.
3. Probar en el navegador: http://localhost:8081/api/galpones
4. Los datos se guardan en un archivo H2 (carpeta `data`, no incluida en el repositorio). Al primer arranque se cargan galpones, mediciones y usuarios de ejemplo. Para volver a ese estado, detener el backend, borrar la carpeta `data` y ejecutarlo de nuevo.

## Limitaciones conocidas
No hay tokens (JWT): los endpoints de administración confían en el encabezado `X-Usuario-Id` y los privilegios de cada rol se aplican en la app. Como mejora se validaría el rol en el servidor con JWT y HTTPS.
