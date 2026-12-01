# Práctica 5 · ListView y Supabase en Android con Kotlin

**Universidad Técnica Estatal de Quevedo (UTEQ)** · Carrera de Telemática  
**Asignatura:** Aplicaciones Móviles – UTEQ 2026  
**Estudiante:** Moisés Panamá · mpanamam@uteq.edu.ec  
**Docente:** Cristian Zambrano Vega, PhD  
**Repositorio:** [Practica-5-listview-supabase-uteq](https://github.com/MoisesPanama/Practica-5-listview-supabase-uteq)

**InfoUTEQ** es una aplicación Android nativa en **Kotlin** que consume tres tablas de **Supabase (PostgreSQL)** mediante el SDK oficial `postgrest-kt` y presenta la información institucional en pantallas con **ListView**, adaptadores propios y **Material Design 3**: noticias, resúmenes semanales en video y revistas mensuales en PDF.

<p align="center">
  <img src="capturas/menu.png" alt="Menú principal de InfoUTEQ" width="198">
  <img src="capturas/noticias.jpg" alt="Listado de noticias institucionales" width="198">
  <img src="capturas/videos.jpg" alt="Listado de resúmenes semanales" width="198">
  <img src="capturas/revistas.jpg" alt="Listado de revistas mensuales" width="198">
</p>

---

## Objetivo de la práctica

Aplicar los conceptos de interfaz de usuario nativa y consumo de servicios en la nube vistos en clase:

- Construir pantallas responsivas con `ConstraintLayout` y componentes de **Material Design 3**.
- Mostrar colecciones de datos en un `ListView` con un adaptador personalizado y reutilización de vistas (`ViewHolder`).
- Consultar una base de datos PostgreSQL alojada en **Supabase** de forma asíncrona con corutinas.
- Deserializar respuestas JSON en modelos Kotlin con `@Serializable` y `kotlinx.serialization`.
- Proteger las credenciales mediante `local.properties` y `BuildConfig`, sin exponerlas en el repositorio.
- Manejar estados de carga, lista vacía, error de red y reintento sin romper la experiencia de usuario.
- Conservar los datos al girar la pantalla mediante `ViewModel` y `StateFlow`.

## ¿Qué hace la aplicación?

Al abrir la app se muestra un **menú principal** con tres tarjetas Material que llevan a cada listado:

| Pantalla | Contenido |
|---|---|
| **Menú** (`MainActivity`) | Logos de la UTEQ, título “Portal informativo” y accesos a Noticias, Resúmenes semanales y Revista mensual. |
| **Noticias** (`NoticiasActivity`) | Las 10 noticias más recientes. Muestra categoría con su color institucional, titular, portada, fecha y enlace. |
| **Videos** (`VideosActivity`) | Los 10 resúmenes semanales más recientes. Portada con botón de reproducción, fecha y enlace a YouTube. |
| **Revistas** (`RevistasActivity`) | Las 10 ediciones mensuales más recientes, ordenadas por año y mes, con portada, período y enlace al PDF. |

Cada listado incluye:

- Encabezado institucional con escudo y identidad de la sección.
- Indicador de carga mientras se consulta Supabase.
- **Pull-to-refresh** para volver a cargar sin salir de la pantalla.
- **Estado vacío** con un mensaje claro y la indicación de deslizar para actualizar.
- **Diálogo de error de conexión** con los botones **Reintentar** y **Cerrar**.
- Enlaces externos que abren el navegador o YouTube mediante un `Intent` implícito.
- Conservación de la lista al girar el dispositivo, sin repetir la consulta.

## Flujo de la aplicación

```text
MainActivity (menú principal)
        │
        ├── NoticiasActivity ──► noticias
        ├── VideosActivity   ──► videos_youtube
        └── RevistasActivity ──► revistas
                    │
                    ▼
        ListadoActivity<T> + ListadoViewModel<T>
                    │
                    ├── EstadoLista.Cargando ──► ProgressBar
                    ├── EstadoLista.Listo    ──► ListView + AdaptadorLista<T>
                    ├── EstadoLista.Listo (vacío) ──► mensaje de lista vacía
                    └── EstadoLista.Fallo    ──► diálogo con Reintentar
                    │
                    ▼
        supabase-kt (PostgREST) + Ktor ──► Supabase Cloud (PostgreSQL + RLS)
```

## Funcionalidades

- [x] Menú principal con `MaterialCardView`, efecto ripple y descripciones accesibles.
- [x] Tres listados con `ListView` y adaptadores propios basados en `BaseAdapter`.
- [x] Reciclado de filas mediante un `ViewHolder` común (`AdaptadorLista.Soporte`).
- [x] Consultas PostgREST ordenadas y limitadas a 10 registros.
- [x] Modelos `@Serializable` con nombres Kotlin propios y mapeo al esquema con `@SerialName`.
- [x] Portadas cargadas con Glide, con imagen de respaldo y esquinas redondeadas.
- [x] Color de la categoría de noticias leído desde `datos_api → objCategoriaNotc → gtColorIdentf`.
- [x] Fechas tolerantes a valores nulos o vacíos.
- [x] Enlaces externos con validación y objetivo táctil de 48 dp.
- [x] Pull-to-refresh en las tres pantallas con `SwipeRefreshLayout`.
- [x] Estado vacío con mensaje específico por sección.
- [x] Diálogo Material de error con **Reintentar** y **Cerrar**.
- [x] Rotación de pantalla sin perder la lista ni recargar innecesariamente.
- [x] Diseño de borde a borde (`edge-to-edge`) respetando las barras del sistema.
- [x] Tema claro fijo, acorde a la identidad visual de la UTEQ.

## Arquitectura del proyecto

| Capa | Clases | Responsabilidad |
|---|---|---|
| **Interfaz** | `MainActivity`, `NoticiasActivity`, `VideosActivity`, `RevistasActivity` y layouts XML | Navegación, encabezados y pintado de cada pantalla. |
| **Presentación** | `ListadoViewModel<T>`, `EstadoLista<T>`, `NoticiasViewModel`, `VideosViewModel`, `RevistasViewModel` | Ejecutar la consulta, exponer estados y conservar los datos al girar. |
| **Comportamiento común** | `ListadoActivity<T>` | Carga, pull-to-refresh, estado vacío, progreso y errores con reintento. |
| **Adaptadores** | `AdaptadorLista<T>`, `NoticiaAdapter`, `VideoAdapter`, `RevistaAdapter` | Inflar filas, reciclar vistas y componer cada elemento. |
| **Datos** | `SupabaseManager`, `Noticia`, `VideoSemanal`, `Revista` | Cliente único de Supabase y modelos serializables de las tablas. |
| **Utilidades** | `Colores`, `Fechas`, `Imagenes`, `Enlaces`, `Ventana`, `SupabaseErrorHandler` | Color de categoría, formato de fechas, Glide, enlaces, barras del sistema y errores. |

La consulta remota se registra una sola vez en el `ViewModel` y se ejecuta en `Dispatchers.IO`; la Activity solo observa el estado con `repeatOnLifecycle`, por lo que la lógica sobrevive al cambio de configuración.

## Tecnologías

| Tecnología | Versión / uso |
|---|---|
| Kotlin | 2.2.10 — lenguaje principal y corutinas. |
| Android Gradle Plugin | 9.5.3 · Gradle 9.6.0 (wrapper). |
| Android SDK | `compileSdk` y `targetSdk` 37 · `minSdk` 26 (Android 8.0). |
| Material Components | 1.14.0 — tarjetas, diálogos y tema Material 3. |
| AppCompat / Activity KTX | 1.8.0 / 1.13.0 — compatibilidad y `viewModels()`. |
| ConstraintLayout | 2.2.2 — estructura de las pantallas y filas. |
| SwipeRefreshLayout | 1.2.0 — gesto de actualización. |
| supabase-kt (`postgrest-kt`) | 3.6.0 — consultas a PostgreSQL. |
| Ktor Client | 3.5.0 — motor HTTP asíncrono. |
| Kotlinx Serialization | 1.11.0 — conversión JSON → modelos. |
| Glide | 4.16.0 — carga de portadas. |
| Lifecycle / ViewModel | Incluido con Activity KTX — `viewModels()`, `repeatOnLifecycle` y `StateFlow`. |

## Requisitos

- Android Studio reciente con JDK 17 o superior (el proyecto se compiló con el toolchain 25 de Gradle).
- SDK de Android 37 instalado.
- Cuenta y proyecto activo en [Supabase](https://supabase.com) con las tablas descritas más abajo.
- Emulador o dispositivo físico con Android 8.0 (API 26) o superior y conexión a Internet.

## Estructura del proyecto

```text
InfoUTEQ/
├── app/src/main/
│   ├── java/com/uteq/software/infouteq/
│   │   ├── MainActivity.kt
│   │   ├── ui/
│   │   │   ├── NoticiasActivity.kt · VideosActivity.kt · RevistasActivity.kt
│   │   │   ├── NoticiasViewModel.kt · VideosViewModel.kt · RevistasViewModel.kt
│   │   │   └── base/
│   │   │       ├── EstadoLista.kt
│   │   │       ├── ListadoViewModel.kt
│   │   │       └── ListadoActivity.kt
│   │   ├── adapters/
│   │   │   ├── AdaptadorLista.kt
│   │   │   ├── NoticiaAdapter.kt
│   │   │   ├── VideoAdapter.kt
│   │   │   └── RevistaAdapter.kt
│   │   ├── models/
│   │   │   ├── Noticia.kt
│   │   │   ├── VideoSemanal.kt
│   │   │   └── Revista.kt
│   │   ├── data/
│   │   │   └── SupabaseManager.kt
│   │   └── utils/
│   │       ├── Colores.kt · Fechas.kt · Imagenes.kt
│   │       ├── Enlaces.kt · Ventana.kt
│   │       └── SupabaseErrorHandler.kt
│   ├── res/
│   │   ├── drawable/ · drawable-nodpi/ · mipmap-*/
│   │   ├── layout/
│   │   │   ├── activity_main.xml
│   │   │   ├── activity_noticias.xml · activity_videos.xml · activity_revistas.xml
│   │   │   └── item_noticia.xml · item_video.xml · item_revista.xml
│   │   └── values/
│   │       ├── colors.xml · strings.xml · styles.xml
│   │       └── themes.xml · values-night/themes.xml
│   └── AndroidManifest.xml
├── capturas/
├── gradle/libs.versions.toml
├── build.gradle.kts · settings.gradle.kts
├── local.properties        # credenciales locales (ignorado por Git)
└── README.md
```

## Base de datos

La aplicación solo necesita permisos de **lectura** sobre estas tablas:

| Tabla | Columnas | Uso en la app |
|---|---|---|
| `noticias` | `id`, `titulo`, `categoria`, `fecha_publicacion`, `url`, `imagen`, `datos_api` | Titular, categoría, portada, fecha y enlace. El color de la categoría se obtiene de `datos_api`. |
| `videos_youtube` | `id`, `titulo`, `fecha_publicacion`, `url`, `imagen`, `datos_api` | Título, portada, fecha y enlace al video. |
| `revistas` | `id`, `titulo`, `anio`, `mes`, `url`, `imagen`, `datos_api` | Título, portada, período (año/mes) y enlace al PDF. |

Consultas principales:

```kotlin
// Noticias y videos: los 10 más recientes
cliente.from("noticias").select {
    order("fecha_publicacion", Order.DESCENDING)
    limit(10)
}.decodeList<Noticia>()

// Revistas: ordenadas por año y mes descendentes
cliente.from("revistas").select {
    order("anio", Order.DESCENDING)
    order("mes", Order.DESCENDING)
    limit(10)
}.decodeList<Revista>()
```

Las tres tablas tienen **Row Level Security (RLS)** activado con una política de solo lectura (`SELECT`) para el rol `anon`. La app nunca inserta, actualiza ni elimina registros.

## Configuración

1. Clona el repositorio y ábrelo en Android Studio:
   ```bash
   git clone https://github.com/MoisesPanama/Practica-5-listview-supabase-uteq.git
   ```
2. En la raíz del proyecto crea o edita `local.properties` (este archivo **no** se sube al repositorio):
   ```properties
   sdk.dir=C\:\\ruta\\a\\tu\\Android\\Sdk
   SUPABASE_URL=https://TU_PROYECTO.supabase.co
   SUPABASE_KEY=TU_CLAVE_PUBLICABLE
   ```
   Usa siempre la clave **publicable / anon**; nunca la clave `service_role`.
3. Sincroniza Gradle con **Sync Project with Gradle Files**.
4. Ejecuta la app en un emulador o dispositivo con **Run ▶**.

`app/build.gradle.kts` lee esas dos propiedades y las expone como `BuildConfig.SUPABASE_URL` y `BuildConfig.SUPABASE_KEY`. Si faltan, la app muestra un error controlado en lugar de cerrarse.

Si usas tu propio proyecto de Supabase, crea las tres tablas con las columnas indicadas, habilita RLS y agrega una política `SELECT` para `anon`. Los nombres y tipos deben coincidir con los modelos (`fecha_publicacion` como fecha/texto y `datos_api` como `jsonb`).

## Cómo ejecutar

Desde Android Studio basta con **Run ▶**. También puedes compilar el APK de depuración desde la terminal:

```bash
# Windows
.\gradlew.bat assembleDebug

# Linux / macOS
./gradlew assembleDebug
```

El APK se genera en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Detalles de calidad

| Mejora | Implementación |
|---|---|
| **Reintento** | El diálogo de error incluye **Reintentar** y **Cerrar**; el detalle técnico se registra en `Log`, no se muestra al usuario. |
| **Estado vacío** | Bloque con ícono y mensaje propio por sección, además de la indicación de deslizar para actualizar. |
| **Pull-to-refresh** | `SwipeRefreshLayout` envuelve el `ListView` de las tres pantallas y conserva los datos previos durante la recarga. |
| **Rotación** | `ListadoViewModel<T>` + `StateFlow`; la consulta no se repite al girar y el diálogo de error se muestra una sola vez. |
| **Accesibilidad** | `contentDescription` en logos, portadas (con el título), botón de reproducción, carga y enlaces; enlaces de 48 dp y navegación por teclado. |
| **Feedback táctil** | Ripple verde institucional en las tarjetas del menú y fondo seleccionable en los enlaces. |
| **Bordes del sistema** | `enableEdgeToEdge()` y aplicación de insets mediante la utilidad `Ventana`. |

## Evidencias adicionales

**Giro de pantalla:** el listado se conserva y no se vuelve a consultar.

<p align="center">
  <img src="capturas/giro-pantalla.jpg" alt="Listado en orientación horizontal" width="440">
</p>

**Error de conexión con reintento y estado sin datos:**

<p align="center">
  <img src="capturas/error-reintentar.jpg" alt="Diálogo de error de conexión con Reintentar y Cerrar" width="200">
  <img src="capturas/estado-sin-datos.png" alt="Mensaje cuando no hay datos o falla la carga" width="200">
</p>

## Alcance de la práctica

- La aplicación realiza únicamente operaciones de **lectura** (`SELECT`) sobre Supabase mediante la clave publicable y políticas RLS.
- No incluye autenticación de usuarios ni escritura de datos.
- Las portadas y los enlaces apuntan a contenido público de la UTEQ y YouTube; la app solo los presenta.
- Las capturas se tomaron en un emulador Pixel 9 Pro (1280 × 2856) con el tema claro del sistema.

## Verificación

- Compilación correcta con `.\gradlew.bat assembleDebug`.
- `.\gradlew.bat lintDebug` sin errores; solo quedan avisos informativos de versiones disponibles y del icono de launcher de la plantilla.
- Consultas, pull-to-refresh, rotación, estado vacío y diálogo de error con reintento verificados en ejecución.

---

Docente: Cristian Zambrano Vega, PhD · UTEQ
