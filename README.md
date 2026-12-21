# Ramsung Launcher

Proyecto inicial Android nativo inspirado en TouchWiz 2.0, TouchWiz 3.0 y Nature UX.

## Compilar en GitHub Actions
1. Crea un repositorio vacío en GitHub.
2. Sube todos los archivos de esta carpeta a la rama `main`.
3. Abre la pestaña Actions y ejecuta **Build Ramsung Launcher APK** (o espera al push).
4. Abre la ejecución terminada y descarga el Artifact `Ramsung-Launcher-debug`.
5. Dentro encontrarás `app-debug.apk`.

## Alcance de esta primera versión
- Actividad seleccionable como launcher HOME.
- Escritorio y cajón de aplicaciones básico.
- Aplicaciones recreadas de demostración.
- Tiendas con catálogo ficticio y campo para guardar una dirección de servidor.
- Ramsung Browser utiliza Android System WebView (basado normalmente en Chromium); no incorpora un Chromium autónomo.
- S Voice usa el reconocedor de voz que el dispositivo tenga disponible.
- R+ Social es local y no se conecta a Google+.
- Phone Preview es una maqueta visual dentro de la app, no una captura real de la pantalla física.

## Requisitos
Android Studio/Gradle 8.9, JDK 17, Android SDK Platform 35 para compilación. Min SDK 23. Para tu Android 11 la app puede instalarse si el APK se compila correctamente.

Este es un prototipo inicial. No contiene servicios de tienda reales ni descargas de APKs de terceros.
