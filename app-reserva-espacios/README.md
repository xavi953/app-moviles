# App Reserva de Espacios — Duoc UC Sede Viña del Mar (Versión EFT)

Aplicación Android nativa (Kotlin + Jetpack Compose + Room + Retrofit) integrada con microservicios propios en **Spring Boot** y consumo de **API externa (Open-Meteo)**, con suite de **pruebas unitarias JUnit 5/MockK** y firma **Release APK** lista.

## Cumplimiento de Requisitos
- **Consumo de API externa:** Open-Meteo (`ExternalApiService.kt` + `ClimaRepository.kt`) mostrando el clima actual de Viña del Mar en `InicioScreen`.
- **Conexión con microservicios Spring Boot:** `ReservaApiService.kt` + `RetrofitClient.kt` + proyecto completo en `../backend-spring-boot/`.
- **Offline-First:** Si el backend está apagado, la app continúa funcionando sin errores usando Room SQLite.
- **Pruebas unitarias:** 6 clases de pruebas en `app/src/test/java/cl/duoc/reservaespacios/` (`./gradlew testDebugUnitTest`).
- **APK firmado (Release):** Configurado en `app/build.gradle.kts` con `keystore.properties` y `app/reserva-espacios-release.jks` (`./gradlew assembleRelease`).
- **Documentación técnica:** Ver `../docs/DOCUMENTACION_TECNICA.md`.

## Credenciales de prueba
| Correo | Contraseña | Rol |
|---|---|---|
| `nan.bernal@profesor.duoc.cl` | `nancy2026` | Docente |
| `agajardo@duoc.cl` | `alejandra2026` | Administrativo |
| `fra.olmos@duoc.cl` | `francisco2026` | Administrador |
