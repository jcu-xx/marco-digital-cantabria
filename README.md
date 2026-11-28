# Marco Digital Cantabria

Aplicación web ligera en un único archivo (`index.html`) pensada para convertir un televisor, una tablet o un navegador de escritorio en un marco digital continuo con rotación de fotografías y reproducción de música aleatoria.

Diseñada originalmente para **LG webOS** (navegable con mando normal sin puntero) y compatible con navegadores modernos como **Chrome** o **Fully Kiosk Browser**.

---

## Características principales

* **Visor híbrido de fotografías:**
  * Modo embebido mediante `<iframe>` para galerías externas o servicios como **Immich Kiosk**.
  * Modo visor local para carpetas de imágenes servidas por HTTP/JSON (con fondo desenfocado y fecha cuando está disponible).
* **Reproductor de música aleatorio:** carga una lista de pistas `.mp3` desde la ruta configurada y reproduce de forma aleatoria con paso automático a la siguiente canción al terminar.
* **Configuración persistente con `localStorage`:** guarda las rutas de fotos y música, además de una lista de rutas favoritas (añadir, seleccionar y borrar).
* **Control pensado para mando de televisor (sin ratón):**
  * Navegación con flechas (`↑`, `↓`, `←`, `→`) y selección con **OK / Enter**.
  * Tecla **`0`**: abre o cierra el modal de **Ajustes del Marco**.
  * Tecla **`1`**: abre o cierra el panel del **Reproductor de Música**.
  * Tecla **Atrás / Back / Escape**: cierra el modal de ajustes si está abierto.
* **Pantalla de inicio (Splash Screen):** carátula inicial con transición suave y cierre automático o manual.

---

## Estructura del proyecto

* `index.html`: contiene los estilos, la estructura de la interfaz y toda la lógica en JavaScript.
* `ogo.jpg` (opcionalmente `ogo.png` o `ogo.jpeg`): logotipo utilizado en la carátula de entrada, el icono de ajustes y el favicon.
* `appinfo.json` (necesario al empaquetar para LG webOS): metadatos de la aplicación webOS (incluyendo `useVirtualMouse: true` si se desea).

---

## Uso en navegadores y tablets

1. Aloja `index.html` y `ogo.jpg` en un servidor web o carpeta accesible por HTTP en tu red local.
2. Abre la dirección en el navegador de tu tablet, ordenador o quiosco (por ejemplo, Fully Kiosk Browser).
3. Abre los ajustes, introduce la URL de fotos y la ruta o URL de tu carpeta de música, guárdala en favoritos si lo deseas y pulsa **Guardar y Aplicar**.

> **Nota sobre rutas relativas:** cuando se ejecuta desde un servidor web (`http://` o `https://`), pueden usarse rutas relativas (como `pistas/` o `fotos/`) siempre que el servidor permita listar el contenido de la carpeta en formato JSON.

---

## Empaquetado e instalación en LG webOS

1. Asegúrate de contar con `appinfo.json`, `index.html` y el logotipo (`ogo.jpg`) en el directorio del proyecto.
2. Empaqueta la aplicación como `.ipk` (por ejemplo, mediante `@webos-tools/cli` o tu flujo automatizado en **GitHub Actions**).
3. Instala el `.ipk` en el televisor utilizando **webOS Dev Manager**.
4. Una vez abierta la app en el televisor, pulsa **`0`** en el mando para abrir **Ajustes del Marco**, introduce las direcciones completas (`http://...`) de tus fotos y música, guárdalas y aplica los cambios.

---

## Autoría y licencia

Diseñado por **J. C. Udías** con apoyo de inteligencia artificial.

Puedes usar, modificar y adaptar este código libremente para uso personal o proyectos comunitarios. Si lo reutilizas o mejoras, se agradece mencionar el proyecto original.
