# Capturas de pantalla de InfoUTEQ

Las imágenes de la entrega están en la carpeta `capturas/` del proyecto (esa
carpeta sí se versiona; `/referencias/` no). Se tomaron en un emulador Pixel 9
Pro (1280 × 2856), orientación vertical salvo la captura de giro, y se
redujeron para que el repositorio no pese de más.

## Capturas incluidas en el README

| Archivo | Contenido |
|---|---|
| `capturas/menu.png` | Menú principal con logos de la UTEQ, título "Portal informativo" y las tres tarjetas (Noticias, Resúmenes semanales y Revista mensual). |
| `capturas/noticias.jpg` | Listado de noticias con categoría, titular, portada, fecha y enlace. Se aprecia el color propio de cada categoría. |
| `capturas/videos.jpg` | Resúmenes semanales con título, portada, botón de reproducción, fecha y enlace a YouTube. |
| `capturas/revistas.jpg` | Revistas mensuales con portada, título, período (año y mes) y enlace al PDF. |
| `capturas/giro-pantalla.jpg` | Un listado en orientación horizontal: los datos se conservan y no se repite la consulta. |
| `capturas/error-reintentar.jpg` | Diálogo Material de error de conexión con los botones **Reintentar** y **Cerrar**. |
| `capturas/estado-sin-datos.png` | Mensaje de lista vacía con la indicación de deslizar para actualizar. |

## Antes de volver a tomarlas

- Completa `SUPABASE_URL` y `SUPABASE_KEY` en `local.properties` con la URL del
  proyecto y la clave publicable/anon. No subas ese archivo a GitHub.
- Verifica que las tablas `noticias`, `videos_youtube` y `revistas` tengan datos.
- Espera a que carguen las imágenes de portada antes de capturar.
- Para el estado vacío o el error, puedes ejecutar sin conexión o con las
  credenciales vacías y luego restaurar `local.properties`.

## Cómo se optimizaron

- Pantallas sin fotografías (`menu.png` y `estado-sin-datos.png`) en PNG a 720 px de ancho.
- Pantallas con portadas (`noticias.jpg`, `videos.jpg`, `revistas.jpg` y
  `error-reintentar.jpg`) en JPG de calidad 88 a 720 px de ancho.
- Captura horizontal (`giro-pantalla.jpg`) en JPG a 960 px de ancho.
