# Reserva de Espacios - Duoc UC Sede Viña del Mar

Aplicación móvil Android para gestionar la reserva de salas, laboratorios y espacios de la Sede Viña del Mar, integrada con microservicios en Spring Boot y consumo de API externa.

## Integrante

* **Xavier Marín** — `xa.marin@duocuc.cl`

## APK Firmado (Release)

* **Descargar APK firmado:** [app-release.apk](./releases/app-release.apk)

## Explicación del caso

Actualmente en la sede las reservas de espacios se solicitan de forma dispersa entre formularios de Notion, calendarios en Teamup y coordinación por WhatsApp. Esta app centraliza todo el proceso en una sola plataforma móvil con separación estricta de vistas según el rol del usuario:

* **Docente:** consulta su próxima reserva, busca espacios disponibles, revisa el calendario por bloques, solicita reservas y registra su ingreso y salida. No tiene acceso a opciones administrativas.
* **Administrativo / Administrador:** visualiza permanentemente la barra superior **VISTA ADMINISTRATIVO / VISTA ADMINISTRADOR**, gestiona solicitudes pendientes (aprobar/rechazar con indicador de lista de espera y ordenamiento), agrega nuevos espacios y carga horarios académicos CSV.

## Solución propuesta

* **App Android:** Kotlin + Jetpack Compose + Material 3 + Room SQLite (offline-first) + Retrofit/OkHttp.
* **Microservicios propios:** Spring Boot 3 (`/api/usuarios`, `/api/espacios`, `/api/reservas`, `/api/reservas/resumen`) con control de acceso por rol.
* **API Externa:** Open-Meteo para mostrar el clima actual de Viña del Mar en la pantalla de Inicio.
* **Pruebas unitarias:** JUnit 5 + MockK + Coroutines Test (`./gradlew testDebugUnitTest`), incluyendo validación de permisos por rol.
* **APK firmado (Release):** Configurado con keystore propio y reglas R8 (`releases/app-release.apk`).

## Diagrama de arquitectura

```mermaid
flowchart LR
    U[Docente / Administrativo] --> APP[App Android Kotlin + Compose]
    APP --> ROOM[(Room SQLite Local)]
    APP --> SB[Microservicios Spring Boot]
    APP --> EXT[API Externa Open-Meteo]
    SB --> DB[(H2 / PostgreSQL)]
```

## Flujo de navegación por rol

```mermaid
flowchart TD
    L[Login Institucional] --> R{Rol del usuario}
    R -->|Docente| D1[Inicio Docente + Clima]
    D1 --> D2[Espacios y Calendario]
    D2 --> D3[Solicitar Reserva]
    D1 --> D4[Mis Reservas: Ingreso/Salida]
    R -->|Administrativo / Administrador| A1[Barra Superior + Panel Solicitudes]
    A1 --> A2[Aprobar / Rechazar Solicitudes]
    A1 --> A3[Nuevo Espacio]
    A1 --> A4[Cargar Horario CSV]
```

## Capturas de pantalla

### Flujo Docente

| Inicio de sesión | Inicio (Clima + Próxima reserva) | Listado de espacios |
| :---: | :---: | :---: |
| ![Login](docs/capturas/1.png) | ![Inicio Docente](docs/capturas/2.png) | ![Espacios](docs/capturas/3uno.png) |

| Calendario del espacio | Solicitar reserva | Mis reservas |
| :---: | :---: | :---: |
| ![Calendario](docs/capturas/3dos.png) | ![Solicitar Reserva](docs/capturas/4.png) | ![Mis Reservas](docs/capturas/5.png) |

| Menú Docente (sin opciones admin) | Cámara nativa (foto de perfil) |
| :---: | :---: |
| ![Menú Docente](docs/capturas/6.png) | ![Cámara](docs/capturas/camara.png) |

### Flujo Administrativo

| Login Administrativo | Panel de Solicitudes (VISTA ADMINISTRATIVO) | Menú Administrativo |
| :---: | :---: | :---: |
| ![Login Admin](docs/capturas/1admin.png) | ![Solicitudes Admin](docs/capturas/2admin.png) | ![Menú Admin](docs/capturas/3admin.png) |

## Credenciales de prueba

| Correo | Contraseña | Rol | Vista |
| :--- | :--- | :--- | :--- |
| `nan.bernal@profesor.duoc.cl` | `nancy2026` | Docente | Solo opciones de docente |
| `agajardo@duoc.cl` | `alejandra2026` | Administrativo | VISTA ADMINISTRATIVO + gestión |
| `fra.olmos@duoc.cl` | `francisco2026` | Administrador | VISTA ADMINISTRADOR + gestión |
