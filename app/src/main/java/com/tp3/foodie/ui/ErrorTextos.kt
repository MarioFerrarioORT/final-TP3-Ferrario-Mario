package com.tp3.foodie.ui

import com.tp3.foodie.data.ErrorApp

fun ErrorApp.mensaje(): String = when (this) {
    ErrorApp.SinConexion -> "No connection. Check that the server is running and try again."
    is ErrorApp.Servidor -> "Server error (${codigo}). Please try again."
    ErrorApp.NoEncontrado -> "We couldn't find this dish."
    ErrorApp.RespuestaInvalida -> "The server sent an invalid response."
}