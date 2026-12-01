# Capturas de pantalla para la entrega

Guarda las imágenes en la carpeta `capturas/` del proyecto (esa carpeta sí se
versiona; `/referencias/` no). Se recomienda usar el emulador o un teléfono en
orientación vertical.

## Capturas obligatorias

1. `capturas/menu.png` — Menú principal
   - Logos de la UTEQ, título "Portal informativo", subtítulo y las tres tarjetas.
   - Que se vea el pie "UTEQ 2026".

2. `capturas/noticias.png` — Listado de noticias
   - Al menos dos noticias con categoría, titular, portada, fecha y enlace.
   - Que se aprecie el color propio de la categoría y la portada con esquinas redondeadas.

3. `capturas/videos.png` — Resúmenes semanales
   - Al menos dos videos con título, portada, botón de reproducción, fecha y enlace.
   - Encabezado con escudo, ícono de YouTube y "UTEQ Noticias".

4. `capturas/revistas.png` — Revista mensual
   - Al menos dos revistas con portada a la izquierda, título verde, "Año: ... Mes ..." y enlace PDF.
   - Encabezado con escudo, ícono de PDF y "UTEQ Revista".

## Capturas opcionales de evidencia

5. `capturas/noticia-abierta.png` — Navegador abierto al tocar el enlace de una noticia.
6. `capturas/video-abierto.png` — YouTube o navegador abierto al tocar la portada o el enlace de un video.
7. `capturas/revista-abierta.png` — Visor PDF o navegador abierto al tocar el enlace de una revista.
8. `capturas/menu-error-config.png` — Diálogo "Error de conexión" si se ejecuta sin credenciales (opcional, no recomendado para la entrega final).
9. `capturas/estado-vacio.png` — Mensaje de lista sin datos y gesto de recarga.
10. `capturas/error-reintentar.png` — Diálogo de error con los botones "Reintentar" y "Cerrar".
11. `capturas/giro-pantalla.png` — Un listado después de girar el dispositivo, conservando los datos.

## Antes de tomar las capturas

- Completa `SUPABASE_URL` y `SUPABASE_KEY` en `local.properties` con la URL del
  proyecto y la clave publicable/anon. No subas ese archivo a GitHub.
- Verifica que las tablas `noticias`, `videos_youtube` y `revistas` tengan datos.
- Espera a que carguen las imágenes de portada antes de capturar.
