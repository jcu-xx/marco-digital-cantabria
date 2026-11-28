# Marco Digital Cantabria

Aplicación web ligera en un único archivo (`index.html`) pensada para convertir un televisor, una tablet o un navegador de escritorio en un marco digital continuo con rotación de fotografías y reproducción de música aleatoria.

Diseñada originalmente para **LG webOS** (navegable con mando normal sin puntero) y compatible con navegadores modernos como **Chrome** o **Fully Kiosk Browser**[span_0](start_span)[span_0](end_span).

---

## Características principales

* **Visor híbrido de fotografías:**
  * Modo embebido mediante `<iframe>` para galerías externas o servicios como **Immich Kiosk**[span_1](start_span)[span_1](end_span).
  * Modo visor local para carpetas de imágenes servidas por HTTP/JSON (con fondo desenfocado y fecha cuando está disponible)[span_2](start_span)[span_2](end_span).
* **Reproductor de música aleatorio:** carga una lista de pistas `.mp3` desde la ruta configurada y reproduce de forma aleatoria con paso automático a la siguiente canción al terminar[span_3](start_span)[span_3](end_span).
* **Configuración persistente con `localStorage`:** guarda las rutas de fotos y música, además de una lista de rutas favoritas (añadir, seleccionar y borrar)[span_4](start_span)[span_4](end_span).
* **Control pensado para mando de televisor (sin ratón):**
  * Navegación con flechas (`↑`, `↓`, `←`, `→`) y selección con **OK / Enter**[span_5](start_span)[span_5](end_span).
  * Tecla **`0`**: abre o cierra el modal de **Ajustes del Marco**[span_6](start_span)[span_6](end_span).
  * Tecla **`1`**: abre o cierra el panel del **Reproductor de Música**[span_7](start_span)[span_7](end_span).
  * Tecla **Atrás / Back / Escape**: cierra el modal de ajustes si está abierto[span_8](start_span)[span_8](end_span).
* **Pantalla de inicio (Splash Screen):** carátula inicial con transición suave y cierre automático o manual[span_9](start_span)[span_9](end_span).

---

## Estructura del proyecto

* `index.html`: contiene los estilos, la estructura de la interfaz y toda la lógica en JavaScript[span_10](start_span)[span_10](end_span).
* `ogo.jpg` (opcionalmente `ogo.png` o `ogo.jpeg`): logotipo utilizado en la carátula de entrada, el icono de ajustes y el favicon[span_11](start_span)[span_11](end_span).
* `appinfo.json` (necesario al empaquetar para LG webOS): metadatos de la aplicación webOS (incluyendo `useVirtualMouse: true` si se desea).

---

## Uso en navegadores y tablets

1. Aloja `index.html` y `ogo.jpg` en un servidor web o carpeta accesible por HTTP en tu red local.
2. Abre la dirección en el navegador de tu tablet, ordenador o quiosco (por ejemplo, Fully Kiosk Browser).
3. Abre los ajustes, introduce la URL de fotos y la ruta o URL de tu carpeta de música, guárdala en favoritos si lo deseas y pulsa **Guardar y Aplicar**[span_12](start_span)[span_12](end_span).

> **Nota sobre rutas relativas:** cuando se ejecuta desde un servidor web (`http://` o `https://`), pueden usarse rutas relativas (como `pistas/` o `fotos/`) siempre que el servidor permita listar el contenido de la carpeta en formato JSON.

---

## Empaquetado e instalación en LG webOS

1. Asegúrate de contar con `appinfo.json`, `index.html` y el logotipo (`ogo.jpg`) en el directorio del proyecto[span_13](start_span)[span_13](end_span).
2. Empaqueta la aplicación como `.ipk` (por ejemplo, mediante `@webos-tools/cli` o tu flujo automatizado en **GitHub Actions**).
3. Instala el `.ipk` en el televisor utilizando **webOS Dev Manager**.
4. Una vez abierta la app en el televisor, pulsa **`0`** en el mando para abrir **Ajustes del Marco**, introduce las direcciones completas (`http://...`) de tus fotos y música, guárdalas y aplica los cambios[span_14](start_span)[span_14](end_span).

---

## Autoría y licencia

Diseñado por **J. C. Udías** con apoyo de inteligencia artificial[span_15](start_span)[span_15](end_span).

Puedes usar, modificar y adaptar este código libremente para uso personal o proyectos comunitarios. Si lo reutilizas o mejoras, se agradece mencionar el proyecto original.
