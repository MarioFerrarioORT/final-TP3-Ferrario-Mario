package com.tp3.foodie.data.remote

import okhttp3.Interceptor
import okhttp3.Response

// Herramienta de pruebas: qué escenario del mock pedir. Se reinicia al cerrar la app.
object ScenarioConfig {
    val escenarios = listOf("normal", "empty", "error", "malformed")

    @Volatile var escenario: String = "normal"
    @Volatile var demoraMs: Int = 0
}

// Agrega las cabeceras del mock a cada pedido de Retrofit
class ScenarioInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val pedido = chain.request().newBuilder()
        if (ScenarioConfig.escenario != "normal") {
            pedido.header("X-Mock-Scenario", ScenarioConfig.escenario)
        }
        if (ScenarioConfig.demoraMs > 0) {
            pedido.header("X-Mock-Delay-Ms", ScenarioConfig.demoraMs.toString())
        }
        return chain.proceed(pedido.build())
    }
}