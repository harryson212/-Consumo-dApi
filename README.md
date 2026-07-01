# API Ghibli — Proyecto Android (Clean Architecture)

Este proyecto sigue **exactamente la misma arquitectura por capas** explicada en tus PDFs
("Consumo de API Rick and Morty" y "Consumo API Android") y en las infografías
(REST/JSON → DTO → Moshi → Retrofit → Repository → UseCase → ViewModel → Compose),
pero consumiendo una API distinta: **Studio Ghibli API** (sin autenticación, sin API key).

```
GET https://ghibliapi.vercel.app/films
```

A diferencia de Rick and Morty (que envuelve la lista en `{"info":..., "results":[...]}`),
esta API devuelve directamente un **array JSON** con las películas de Ghibli. Por eso
`FilmApiService.getFilms()` retorna `List<FilmDto>` en vez de un `FilmResponseDto`.

## Estructura del proyecto (idéntica a la de tus capturas)

```
com.example.apighibli
├── MyApplication.kt              -> @HiltAndroidApp
├── MainActivity.kt               -> @AndroidEntryPoint
├── di/
│   ├── NetworkModule.kt          -> Provee Moshi, OkHttp, Retrofit, FilmApiService
│   └── RepositoryModule.kt       -> @Binds FilmRepositoryImpl -> FilmRepository
├── data/
│   ├── remote/dto/FilmDto.kt     -> Molde exacto del JSON (@JsonClass + @Json)
│   ├── remote/api/FilmApiService.kt -> Interfaz Retrofit (@GET("films"))
│   ├── mapper/FilmMapper.kt      -> FilmDto.toDomain()
│   └── repository/FilmRepositoryImpl.kt
├── domain/
│   ├── model/Film.kt             -> Modelo limpio para la UI
│   ├── repository/FilmRepository.kt -> Interfaz (no sabe nada de Retrofit/Moshi)
│   └── usecase/GetFilmsUseCase.kt
└── ui/
    ├── viewmodel/FilmUiState.kt
    ├── viewmodel/FilmViewModel.kt  -> @HiltViewModel + StateFlow
    ├── screens/FilmScreen.kt
    ├── sections/FilmListSection.kt
    ├── components/FilmCard.kt
    ├── components/LoadingView.kt
    ├── components/ErrorView.kt
    └── theme/ (Color.kt, Type.kt, Theme.kt)
```

## Flujo de datos (igual al diagrama de tus infografías)

```
FilmApiService → FilmRepositoryImpl → FilmRepository → GetFilmsUseCase → FilmViewModel → FilmScreen
```

Los datos bajan (Retrofit → Moshi → DTO → Mapper → Domain → StateFlow → Compose).
Los eventos suben (Compose → ViewModel → UseCase → Repository).

## Stack usado (igual al de tus infografías)

- **Retrofit 2.11.0** — cliente HTTP
- **Moshi 1.15.1 + KSP** — serialización JSON → Kotlin (sin reflexión, adapters generados en compilación)
- **Hilt 2.51.1** — inyección de dependencias
- **Jetpack Compose + Material3** — UI declarativa
- **Coil 2.7.0** — carga de imágenes (`AsyncImage`)
- **Coroutines + StateFlow** — manejo de estado reactivo
- **Version Catalog (`libs.versions.toml`)** — configuración centralizada de versiones

## Cómo abrirlo

1. Descomprime el zip.
2. Abre la carpeta `GhibliApp` con **Android Studio** (Open → selecciona la carpeta).
3. Android Studio detectará el `gradle-wrapper.properties` y descargará Gradle 8.9 automáticamente
   (no incluí el binario `gradle-wrapper.jar` porque es un archivo binario; Android Studio lo regenera solo).
4. Espera el sync de Gradle (descargará Retrofit, Moshi, Hilt, Compose, Coil).
5. Ejecuta la app (▶️). Verás la lista de películas de Studio Ghibli con imagen, director,
   año de estreno, duración y puntaje de Rotten Tomatoes.

## Permiso obligatorio

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Ya está en el `AndroidManifest.xml`. Sin él la app no puede conectarse a internet
(uno de los errores más comunes al probar Retrofit por primera vez, como bien dice tu PDF).

## Diferencias clave frente al ejemplo de Rick and Morty

| Rick and Morty | Studio Ghibli (este proyecto) |
|---|---|
| `character?name=Rick` (con query param) | `films` (sin query param, trae todo) |
| Respuesta envuelta en `info` + `results` | Respuesta es un array JSON directo |
| `CharacterResponseDto` (wrapper) | No hace falta wrapper, `List<FilmDto>` directo |
| Búsqueda por nombre con botón | Carga automática al entrar a la pantalla |
