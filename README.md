# Servicio de Reservas - Club Deportivo

## 1) Implementacion de Spring Cloud OpenFeign

Este servicio usa **OpenFeign** para comunicarse de forma sincronica con el servicio de Canchas.

Flujo de comunicacion:

1. Cliente envia `POST /api/reservas`.
2. Servicio de Reservas valida `canchaId`.
3. Servicio de Reservas llama por Feign a Canchas: `GET /api/canchas/{id}`.
4. Si la cancha existe, guarda la reserva en MySQL.
5. Si la cancha no existe o Canchas no responde, retorna error HTTP controlado.

Ventaja de esta comunicacion:

- Evita crear reservas para canchas inexistentes.
- Mantiene separados los contextos de negocio (Canchas y Reservas).
- Simplifica el consumo HTTP entre microservicios con interfaz Java declarativa.

## 2) Cambios implementados en el proyecto

Cambios en Reservas:

- Se agrego dependencia `spring-cloud-starter-openfeign`.
- Se habilito Feign con `@EnableFeignClients`.
- Se creo cliente Feign `CanchaClient`.
- Se agrego propiedad `canchas.service.url` en configuracion.
- Se modifico `crearReserva` para validar cancha antes de persistir.
- Se agrego `ApiExceptionHandler` para respuestas de error claras.

Archivos modificados/creados:

- `pom.xml`
- `src/main/java/com/clubdeportivo2/servicioreservas/ServicioreservasApplication.java`
- `src/main/java/com/clubdeportivo2/servicioreservas/services/ReservaServicesImpl.java`
- `src/main/java/com/clubdeportivo2/servicioreservas/client/CanchaClient.java`
- `src/main/java/com/clubdeportivo2/servicioreservas/controller/ApiExceptionHandler.java`
- `src/main/resources/application.properties`

## 3) Requisitos para ejecutar Canchas y Reservas

### Servicio de Canchas

- Debe estar levantado en `http://localhost:8081`.
- Debe exponer endpoint: `GET /api/canchas/{id}`.

### Servicio de Reservas

- Corre en puerto `8082`.
- Usa base MySQL `club_deportivo`.
- Endpoint principal para crear reserva: `POST /api/reservas`.

Ejemplo de request:

```json
{
  "canchaId": 1,
  "nombreCliente": "Juan Perez",
  "fecha": "2026-03-18",
  "horaInicio": "10:00:00",
  "horaFin": "11:00:00"
}
```

## 4) Preparar repositorios para publicar en GitHub

Recomendado: un repositorio por servicio.

### A. Publicar Reservas

```bash
git init
git add .
git commit -m "feat: integrar OpenFeign en servicio de reservas"
git branch -M main
git remote add origin https://github.com/<tu-usuario>/servicioreservas.git
git push -u origin main
```

### B. Publicar Canchas

En la carpeta del proyecto Canchas:

```bash
git init
git add .
git commit -m "feat: servicio de canchas"
git branch -M main
git remote add origin https://github.com/<tu-usuario>/serviciocanchas.git
git push -u origin main
```

## 5) URLs de GitHub a entregar

Reemplaza `<tu-usuario>` por tu cuenta real:

- Reservas: `https://github.com/<tu-usuario>/servicioreservas`
- Canchas: `https://github.com/<tu-usuario>/serviciocanchas`

## 6) Nota de compatibilidad

Si tu version de Spring Boot requiere otro release train de Spring Cloud, ajusta la propiedad `spring-cloud.version` en `pom.xml`.
