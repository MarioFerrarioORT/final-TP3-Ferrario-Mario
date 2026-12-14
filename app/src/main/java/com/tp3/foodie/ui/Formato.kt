package com.tp3.foodie.ui

import java.util.Locale

fun Double.comoPrecio(): String = String.format(Locale.US, "\$%.2f", this)