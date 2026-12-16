package com.tp3.foodie.data

sealed interface ErrorApp {
    data object SinConexion : ErrorApp                    // sin red / servidor apagado
    data class Servidor(val codigo: Int) : ErrorApp       // 503, 500, etc.
    data object NoEncontrado : ErrorApp                   // 404
    data object RespuestaInvalida : ErrorApp              // JSON roto (escenario malformed)
}

sealed interface Resultado<out T> {
    data class Exito<T>(val datos: T) : Resultado<T>
    data class Fallo(val error: ErrorApp) : Resultado<Nothing>
}