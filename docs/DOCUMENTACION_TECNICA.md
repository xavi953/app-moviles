# Documentación Técnica — App Reserva de Espacios (Duoc UC Sede Viña del Mar)

**Asignatura:** DSY1105 Desarrollo de Aplicaciones Móviles — Avance EFT (Evaluación Parcial 5)  
**Institución:** Duoc UC Sede Viña del Mar

---

## 1. Contexto y Alineación con el EFT
Actualmente la solicitud de salas y laboratorios de la sede se gestiona de forma fragmentada (Notion, Teamup y WhatsApp). Esta solución móvil nativa en **Kotlin + Jetpack Compose** centraliza el ciclo completo de reservas para **Docentes**, **Administrativos** y **Administradores**, integrando:
1. Persistencia local en SQLite mediante **Room** (modo offline-first).
2. Sincronización con **microservicios propios en Spring Boot** mediante **Retrofit + OkHttp**.
3. Consumo de una **API pública externa** (**Open-Meteo**) para mostrar el clima en tiempo real de Sede Viña del Mar.
4. Suite de **pruebas unitarias** con **JUnit 5, MockK y Coroutines Test**.
5. Configuración completa para **APK firmado en modo Release** con keystore RSA-2048 y reglas R8.

---

## 2. Arquitectura del Sistema

```text
+---------------------------------------------------------------+
|                ANDROID APP (Kotlin + Compose)                 |
|  UI (Screens) -> ViewModels (StateFlow) -> Repositories       |
|                     |                         |               |
|                     v                         v               |
|            Room SQLite (Local)       Retrofit + OkHttp        |
+-----------------------------------------+-------------+-------+
                                          |             |
                      REST JSON (HTTP)    |             | HTTPS (JSON)
                                          v             v
                    +-------------------------+  +----------------------+
                    | Backend Spring Boot 3   |  | API Externa          |
                    | /api/usuarios           |  | Open-Meteo Forecast  |
                    | /api/espacios           |  | (Viña del Mar)       |
                    | /api/reservas           |  +----------------------+
                    | (H2 / PostgreSQL)       |
                    +-------------------------+
```

### Estrategia Offline-First
Cada repositorio (`UsuarioRepository`, `EspacioRepository`, `ReservaRepository`) intenta sincronizar primero contra el microservicio Spring Boot. Si el servidor no está encendido o no hay conexión, la aplicación continúa operando de forma transparente sobre Room SQLite sin caídas ni pantallas en blanco.

---

## 3. Consumo de API Externa (Open-Meteo)
- **URL Base:** `https://api.open-meteo.com/v1/`
- **Endpoint:** `GET /forecast?latitude=-33.0246&longitude=-71.5518&current_weather=true`
- **Interfaz:** `ExternalApiService.kt` y `ClimaRepository.kt`
- **Visualización:** Tarjeta de clima en tiempo real en `InicioScreen.kt` (temperatura en °C y condición meteorológica de Viña del Mar).

---

## 4. Microservicios Spring Boot (`backend-spring-boot/`)
- **Tecnologías:** Spring Boot 3.3.5, Java 17, Spring Web, Spring Data JPA, H2 (listo para demo) y driver PostgreSQL incluido.
- **Endpoints expuestos (puerto `8080`):**
  - `GET /api/usuarios/ping` — Estado del servidor.
  - `POST /api/usuarios/login` — Autenticación de usuarios institucionales.
  - `GET /api/usuarios` / `PUT /api/usuarios/{correo}/foto` — Gestión de perfiles.
  - `GET /api/espacios`, `POST /api/espacios`, `PUT /api/espacios/{nombre}`, `DELETE /api/espacios/{nombre}`.
  - `GET /api/reservas`, `POST /api/reservas`, `PUT /api/reservas/{id}`, `PATCH /api/reservas/{id}/estado`, `DELETE /api/reservas/{id}`.

### Cómo levantar el backend
```bash
cd backend-spring-boot
mvn spring-boot:run
```
*(En el emulador Android la app ya apunta a `http://10.0.2.2:8080/api/`. Si pruebas en un teléfono físico, cambia `BASE_URL` en `network/NetworkURL.kt` a la IP local de tu PC).*

---

## 5. Pruebas Unitarias
Ubicadas en `app-reserva-espacios/app/src/test/java/cl/duoc/reservaespacios/`:
- `ValidacionesTest.kt` — Validación de correos `@duoc.cl`, `@profesor.duoc.cl`, rechazo de `@duocuc.cl`, contraseñas y formularios de espacio.
- `FechasTest.kt` — Ordenamiento de fechas, bloques horarios y utilidades de tiempo.
- `ReservaRepositoryTest.kt` — Sincronización con Spring Boot y fallback offline con MockK.
- `UsuarioRepositoryTest.kt` — Login remoto, manejo de HTTP 401 y fallback offline.
- `ClimaRepositoryTest.kt` — Consumo y mapeo de la API externa Open-Meteo.
- `SolicitarReservaViewModelTest.kt` — Estado del formulario de reserva y filtrado de bloques.

Ejecución desde terminal:
```bash
cd app-reserva-espacios
./gradlew testDebugUnitTest
```

---

## 6. Generación de APK Firmado (Modo Release)
El proyecto ya incluye el archivo de firma `app/reserva-espacios-release.jks`, `keystore.properties` y las reglas R8 en `app/src/main/keepRules/rules.keep`.

Para compilar el APK firmado:
```bash
cd app-reserva-espacios
./gradlew assembleRelease
```
Salida generada:
`app-reserva-espacios/app/build/outputs/apk/release/app-release.apk`
