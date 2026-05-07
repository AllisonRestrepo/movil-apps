# Taller 03: App del Clima con MVVM y Jetpack Compose

## 1. Guía de Configuración
- **API Key:** Ya integrada en `WeatherRepository.kt`.
- **Ejecución:** Conectar dispositivo o emulador y presionar `Shift + F10`.
- **Dependencias:** Se han configurado automáticamente en el `libs.versions.toml`.

## 2. Conceptos Clave Aplicados
- **MVVM:** El `WeatherViewModel` actúa como puente entre el `WeatherRepository` y la `WeatherScreen`.
- **StateFlow:** La UI usa `collectAsStateWithLifecycle()` para observar los cambios en `WeatherUiState`.
- **Retrofit:** Utilizado para conectar con `api.openweathermap.org`.
- **Room:** Las búsquedas se guardan automáticamente y se muestran en una `LazyRow` de `SuggestionChip`.
- **Coil:** Maneja la carga asíncrona de iconos del clima desde la URL de OpenWeather.
- **Lottie:** Proporciona una experiencia de carga profesional mediante animaciones JSON.

## 3. Actividad IA
Se utilizó IA para el diseño del **Gradiente Dinámico**. La lógica detecta palabras clave en la descripción del clima (ej: "nublado") y cambia suavemente el color del fondo usando `animateColorAsState` para una sensación moderna de "Android 2026".

## 4. Estructura del Proyecto
- `data/`: Modelos, API Service, Room Database.
- `viewmodel/`: Lógica de estado y llamadas a corrutinas.
- `ui/`: Componentes Compose, pantallas y temas.
