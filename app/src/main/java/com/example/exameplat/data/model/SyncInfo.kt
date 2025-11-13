package com.example.exameplat.data.model

/**
 * Información sobre la última sincronización de datos offline.
 * Por ahora solo guardamos el instante en milisegundos.
 */
data class SyncInfo(
    val lastUpdatedMillis: Long?
)
