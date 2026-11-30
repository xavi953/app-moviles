package cl.duoc.reservaespacios.network

object NetworkURL {
    // Emulador Android -> Spring Boot local en puerto 8080.
    // Para teléfono físico o nube, reemplaza por tu IP/dominio (ej: "http://192.168.1.50:8080/api/")
    const val BASE_URL = "http://10.0.2.2:8080/api/"

    // API externa pública sin API Key: clima actual en Viña del Mar (Duoc UC Sede Viña del Mar)
    const val EXTERNAL_WEATHER_BASE_URL = "https://api.open-meteo.com/v1/"
    const val VINA_DEL_MAR_LAT = -33.0246
    const val VINA_DEL_MAR_LON = -71.5518
}
