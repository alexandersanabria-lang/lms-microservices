# LMS Microservicios – Evaluación N°04 (Spring Boot / Spring Cloud)

Módulo elegido: **Plataforma de Cursos (LMS)**

## Arquitectura

| Servicio          | Puerto | Función                                            |
|--------------------|--------|-----------------------------------------------------|
| config-server       | 8888   | Configuración centralizada (Spring Cloud Config)   |
| eureka-server        | 8761   | Service Discovery                                  |
| api-gateway          | 8080   | Enrutamiento (`/api/usuarios`, `/api/cursos`, `/api/inscripciones`) |
| ms-usuarios           | 8081   | Registro de estudiantes                            |
| ms-cursos              | 8082   | Gestión de cursos y contenido                       |
| ms-inscripciones        | 8083   | Inscripción y seguimiento de avance (llama a ms-usuarios y ms-cursos con Circuit Breaker + Retry) |

Cada microservicio tiene su propia base de datos MySQL (`usuarios_db`, `cursos_db`, `inscripciones_db`).

## Cómo ejecutar todo con Docker Compose

Requisitos: Docker Desktop instalado y corriendo.

```bash
cd lms-microservices
docker-compose up --build
```

Esto construye las 6 imágenes (usa Maven dentro de cada Dockerfile, no necesitas tener Maven instalado localmente) y levanta las 3 bases de datos MySQL.

**Espera 1-2 minutos** después de que todo arranque, porque cada microservicio necesita registrarse en Eureka y el Config Server debe estar arriba primero.

## Verificar que todo esté funcionando

1. Eureka Dashboard: http://localhost:8761 → debes ver `MS-USUARIOS`, `MS-CURSOS`, `MS-INSCRIPCIONES`, `API-GATEWAY` registrados como `UP`.
2. Health checks:
   - http://localhost:8081/actuator/health
   - http://localhost:8082/actuator/health
   - http://localhost:8083/actuator/health
3. Importa `postman/LMS-Microservicios.postman_collection.json` en Postman y ejecuta las peticiones en orden (01 a 15).

## Probar el Circuit Breaker (requerimiento #5 - Resiliencia)

1. Con todo levantado, ejecuta la petición **09 - Inscribir Usuario en Curso**. Debe funcionar (201 Created).
2. Detén ms-cursos: `docker stop ms-cursos`
3. Vuelve a ejecutar la petición **15**. Después de los 3 reintentos (Retry) fallidos, Resilience4j abre el Circuit Breaker y responde con el mensaje: *"No fue posible consultar el servicio. Intente nuevamente. (ms-cursos)"*
4. Levanta de nuevo el servicio: `docker start ms-cursos` y repite la inscripción para ver que vuelve a funcionar (Circuit Breaker en half-open → closed).

## Notas para la sustentación

- **Descubrimiento de servicios**: los microservicios no llaman por IP fija, se llaman por nombre (`lb://ms-usuarios`, `@FeignClient(name="ms-cursos")`), Eureka resuelve la dirección real.
- **Config Server**: todos los `application.yml` de cada microservicio son mínimos porque el puerto, la conexión a BD y los mensajes personalizados vienen del `config-server/src/main/resources/config-repo/*.yml`.
- **Resiliencia**: revisa `InscripcionService.java` — los métodos `consultarUsuario` y `consultarCurso` tienen `@CircuitBreaker` + `@Retry`, con métodos `fallback...` que devuelven el mensaje alternativo.
- **Persistencia**: cada microservicio tiene su propio `application.yml` (vía config server) con su propia base de datos — no hay tablas compartidas.

## Estructura de carpetas

```
lms-microservices/
├── config-server/          
├── eureka-server/           
├── api-gateway/              
├── ms-usuarios/               
├── ms-cursos/                  
├── ms-inscripciones/            
├── sql-scripts/                  (scripts SQL de cada base)
├── postman/                       (colección para probar todo)
└── docker-compose.yml
```

## Subir a GitHub

```bash
cd lms-microservices
git init
git add .
git commit -m "GLAB LMS Microservicios - Spring Cloud"
git remote add origin https://github.com/alexandersanabria-lang/lms-microservices.git
git branch -M main
git push -u origin main
```
