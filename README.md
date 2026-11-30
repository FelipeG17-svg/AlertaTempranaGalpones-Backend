# Alerta Temprana de Galpones - Backend

Microservicio REST (Spring Boot 4, Java 21, JPA, H2) de la app Android "Alerta Temprana de Galpones".
Autor: Felipe Garrido · Duoc UC, sede Melipilla · DSY1105 sección 001D.

App móvil: https://github.com/FelipeG17-svg/AlertaTempranaGalpones

## Endpoints (puerto 8081)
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

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA con Java 21.
2. Ejecutar `GalponesApplication`. Debe verse `Started GalponesApplication` en el puerto 8081.
3. Probar en el navegador: http://localhost:8081/api/galpones
4. Los datos se guardan en un archivo H2 (carpeta `data`, no incluida en el repositorio) y al primer arranque se cargan galpones y mediciones de ejemplo.