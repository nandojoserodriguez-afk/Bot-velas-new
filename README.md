# Bot Velas

Proyecto Android nativo Kotlin/Jetpack Compose. Namespace: `com.botvelas.app`.

## Abrir
1. Extraer el ZIP.
2. Android Studio → Open → seleccionar la carpeta `BotVelas`.
3. Esperar la sincronización de Gradle.
4. Ejecutar en el teléfono.

## Estado de esta base
- Pantalla inicial propia.
- Motor de estrategia SMA10 + RSI14 Wilder con filtros indicados.
- Servicio de accesibilidad registrado para detectar la app Quotex.
- La ejecución automática está deliberadamente deshabilitada.

## Pendiente antes de automatizar
La captura de pantalla debe calibrarse contra el gráfico real y verificarse la extracción OHLC. Además, la interfaz de Quotex debe permitir identificar de forma fiable activo, payout, importe, vencimiento, botones y modo DEMO. No se debe emitir una orden si cualquiera de esos datos no está verificado.
