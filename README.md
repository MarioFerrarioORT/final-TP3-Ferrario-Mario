# Foodie

App Android de pedidos de comida, hecha con Kotlin y Jetpack Compose.
Examen final de **Taller de Programación 3** (ORT, Analista de Sistemas), 2.ª fecha, 17/12/2026. Trabajo individual.

- **Autor:** Mario Ferrario
- **Docente:** Martín Rivas
- **Diseño en Figma:** https://www.figma.com/design/cVd5uszB11RPtP3HQdAFJY

## Versiones usadas

| Componente | Versión |
|---|---|
| Android Studio | 24.0.4.1 |
| Android Gradle Plugin | 9.5.3 
| Gradle | 9.6.0 |
| Kotlin | 2.2.10 (el incluido en AGP 9) |
| KSP | 2.3.12 |
| Compose BOM | 2026.02.01 |
| Navigation Compose | 2.10.2 |
| Hilt | 2.60.1 (hilt-navigation-compose 1.4.0) |
| Retrofit + Gson | 3.0.0 |
| Room | 2.8.5 |
| Coil | 2.7.0 |
| minSdk / compileSdk / targetSdk | 26 / 37 / 36 |

`targetSdk` está en 36 a propósito: desde Android 17 las apps que apuntan a la API 37 necesitan el permiso `ACCESS_LOCAL_NETWORK` para hablar con direcciones de red local como `10.0.2.2`, que es la que usa el emulador para llegar al servidor de pruebas.

## Cómo ejecutarla

1. **Servidor de pruebas.** Con el mock provisto por la cátedra (Python 3), desde la carpeta que contiene `mock/`:
   ```
   py mock/server.py
   ```
   (Para un celular físico: `py mock/server.py --host 0.0.0.0`.)
2. **Abrir el proyecto** en Android Studio, sincronizar Gradle y ejecutar en un emulador.

## Configurar la URL del servidor

La URL base está en una sola constante: `app/src/main/java/com/tp3/foodie/data/remote/AppConfig.kt`.

```kotlin
const val BASE_URL = "http://10.0.2.2:8000/"
```

| Dónde corre la app | Valor |
|---|---|
| Emulador de Android Studio | `http://10.0.2.2:8000/` (por defecto) |
| Celular real, por Wi-Fi | `http://IP_DE_LA_PC:8000/` (misma red, mock con `--host 0.0.0.0`) |
| Celular real, por USB | `http://localhost:8000/` y ejecutar antes `adb reverse tcp:8000 tcp:8000` |

La URL debe terminar en `/`. No hay contraseñas ni claves en el repositorio.

## Pantallas

| # | Pantalla | Composable / ViewModel | Qué hace |
|---|---|---|---|
| S01 | Splash | `SplashScreen` | Logo de Foodie y paso automático al Home |
| S02 | Home | `HomeScreen` / `HomeViewModel` | Buscador, categorías, platos destacados (carrusel) y populares, desde el servidor |
| S03 | Detail (Food) | `DetailScreen` / `DetailViewModel` | Detalle del plato, talla S/M/L, cantidad, favorito y "Add to cart" |
| S04 | Cart | `CartScreen` / `CartViewModel` | Pestañas Active / Previous, resumen con totales y Checkout |

Cada captura va junto a su referencia del Figma:

| Figma | App |
|---|---|
| <img src="docs/figma/splash.png" width="240"> | <img src="docs/screenshots/splash.png" width="240"> |
| <img src="docs/figma/home.png" width="240"> | <img src="docs/screenshots/home.png" width="240"> |
| <img src="docs/figma/detail.png" width="240"> | <img src="docs/screenshots/detail.png" width="240"> |
| <img src="docs/figma/cart.png" width="240"> | <img src="docs/screenshots/cart.png" width="240"> |

## Arquitectura

```
Pantalla (Compose, sin estado) → Route → ViewModel (Hilt) → FoodieRepository → Retrofit (platos, tienda)
                                                                             → Room (carrito, pedidos, favoritos)
```

- **Un único repositorio** (`data/repository/FoodieRepository`) coordina Retrofit y Room. Las pantallas no llaman a Retrofit ni a ningún DAO.
- **Separación de modelos:** DTO (`data/remote/dto`) → modelo de la app (`model`) ← Entity de Room (`data/local/entity`), con conversores en `data/mapper`.
- **Hilt:** `@HiltAndroidApp` en `FoodieApp`, `@AndroidEntryPoint` en `MainActivity`, `@HiltViewModel` en los ViewModels, y módulos de red y de base de datos en `di/`.
- **Estado:** cada pantalla recibe un estado inmutable y devuelve eventos (*state hoisting*). Los ViewModels sobreviven a la rotación y no repiten la consulta.
- **Dinero:** se calcula en la app. Subtotal, envío (leído de `GET /v1/store`) y total; con el carrito vacío el envío es $0.00. El pedido guarda los montos congelados al hacer Checkout.

```
com.tp3.foodie
├── data
│   ├── local        (Room: entidades, DAOs, base de datos)
│   ├── remote       (Retrofit: API, DTOs, configuración)
│   ├── mapper       (conversores DTO/Entity ↔ modelo)
│   └── repository   (FoodieRepository)
├── di               (módulos de Hilt)
├── model            (Dish, DishDetail, CartLine, Order, ...)
└── ui               (theme, components, navigation, screens)
```

## Persistencia y errores

- **Room:** carrito (una línea por plato y talla), pedidos con montos congelados y favoritos. Sobreviven al cerrar y volver a abrir la app.
- **Errores (503, sin conexión, JSON inválido):** se muestra el mensaje con **Retry**, que repite la última consulta. Un fallo no borra el carrito, los pedidos ni los favoritos.
- **Plato inexistente (404):** se informa y se puede volver.

## Panel de pruebas del mock

Para provocar los escenarios del servidor (`empty`, `error`, `malformed`) y una demora artificial, **mantené apretado el título "Home"**. Elegí el escenario y *Apply and reload*. Un interceptor de OkHttp envía las cabeceras `X-Mock-Scenario` y `X-Mock-Delay-Ms`. Al cerrar la app vuelve a `normal`.

## Pruebas

Tests unitarios en `app/src/test`: cálculo del carrito (caso de control $30.47) y lectura de los JSON del servidor.

## Fuera de alcance

Login, Firebase, pagos, reseñas, menú lateral, ajustes y perfil (muestran un aviso "Coming soon"), caché sin conexión del catálogo y tema oscuro.