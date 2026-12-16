package com.tp3.foodie.ui

import java.util.Locale
import java.text.SimpleDateFormat
import java.util.Date
import java.text.Normalizer

//Formato para los precios
fun Double.comoPrecio(): String =
    String.format(Locale.US, "\$%.2f", this)

//Formato para las fechas
fun Long.comoFecha(): String =
    SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.US).format(Date(this))

//Formato para búsqueda sin mayúsculas ni tildes
fun String.normalizado(): String =
    Normalizer.normalize(lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{Mn}+"), "")