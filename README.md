<p align="center"><img src="docs/logo.svg" width="112" alt=""></p>
<h1 align="center">DNShield</h1>
<p align="center">Bloquea anuncios y rastreadores en todo el móvil Android. Gratis y sin root.</p>
<p align="center">
  <a href="https://github.com/VortexJer/DNShield/releases/latest"><b>Descargar</b></a> ·
  <a href="#instalar">Instalar</a> ·
  <a href="#qué-puede-hacer">Qué puede hacer</a> ·
  <a href="#qué-no-puede-hacer">Qué no puede</a>
</p>

<p align="center"><img src="docs/cover.webp" alt="El escudo de DNShield deja pasar las señales verdes y rebota las rojas delante de un móvil"></p>

> **In English:** an ad and tracker blocker for the whole Android phone, working at DNS level through a local VPN. Free, no root, no account. The app is in Spanish.

<p align="center"><img src="docs/demo.webp" alt="Las consultas de un móvil llegan a DNShield: las normales pasan y las de anuncios caen"></p>
<p align="center"><sub>Dominios reales pasados por la lista que trae la app, con 189.780 dominios bloqueados.</sub></p>

Cada vez que una app quiere cargar un anuncio, primero pregunta dónde está. DNShield responde a esas preguntas dentro de tu móvil y no contesta a las que llevan a anuncios o rastreadores. El resto del tráfico va directo, así que apenas gasta batería.

<p align="center"><img src="docs/pantallas.webp" alt="Tres pantallas: el interruptor de Inicio, la Actividad con 242 bloqueos de 976 peticiones, y Protección"></p>
<p align="center"><sub>En estas capturas, una de cada cuatro peticiones del móvil era para anuncios o rastreo.</sub></p>

## Instalar

Android 8 o posterior.

1. Desde el móvil, descarga **`DNShield.apk`** de la [última versión](https://github.com/VortexJer/DNShield/releases/latest).
2. Ábrelo. Android te pedirá permiso para instalar apps de ese origen: acéptalo.
3. Abre DNShield, toca el interruptor grande y acepta la conexión VPN.

Es una VPN local: sirve para ver las consultas DNS dentro del teléfono y no lleva tu navegación a ningún servidor nuestro.

## Si algo falla

**Se cuelan anuncios.** Mira estos tres ajustes:

- **DNS privado** (Ajustes de Android → Red): en *Automático* o *Desactivado*. Con un servidor puesto, Android se salta el filtro.
- **Chrome** → Privacidad y seguridad → Usar DNS seguro: *desactivado*.
- **VPN siempre activa** (desde los ajustes de DNShield): actívala para que Android no la cierre.

**Una app o una web no carga.** En **Actividad**, busca el dominio bloqueado y permítelo con un toque. Si tienes prisa, pausa la protección o deja fuera esa app.

**Acabas de permitir algo y sigue sin cargar.** Android recuerda la respuesta unos minutos. Espera un poco o cierra y abre la app.

**Se apaga sola.** El ahorro de batería de algunos móviles cierra las VPN. Activa **VPN siempre activa** y quita a DNShield la restricción de batería.

## Qué puede hacer

- **66 listas públicas** de anuncios, rastreadores y webs peligrosas, para activar las que quieras.
- **Ver qué hace tu móvil:** cada dominio que piden tus apps y qué empresas te rastrean más. Desde ahí bloqueas o permites con un toque.
- **Elegir servidor DNS:** Cloudflare, Quad9, AdGuard, Mullvad y otros, o el tuyo. También cifrado (DoH y DoT).
- **Tus reglas**, con la sintaxis de AdGuard, y apps que quieras dejar fuera.
- **Pausar** cuando algo no cargue.

## Funciona

En la prueba de [adblock.turtlecute.org](https://adblock.turtlecute.org/) con Chrome, el bloqueo pasa del 7 % sin DNShield al **80 %** con él. En reposo usa 0,4 segundos de procesador cada dos minutos y unos 41 MB de memoria.

También se ha probado contra respuestas DNS falsas, paquetes corruptos y certificados caducados.

## Qué no puede hacer

- **Quitar los anuncios de la app de YouTube.** Vienen del mismo sitio que los vídeos.
- **Convivir con otra VPN.** Android solo permite una a la vez.

## Privacidad

No hay cuenta, ni servidor nuestro, ni estadísticas de uso. La lista de dominios que ves en Actividad se queda en el teléfono. Las consultas permitidas van al servidor DNS que tú elijas.

## Desarrollo

```bash
./gradlew assembleRelease      # JDK 17 y el SDK de Android
```

En `tools/` están las pruebas de DNS, consumo y seguridad.

## Licencia

GPL-3.0. Incluye datos públicos de AdGuard con sus propias licencias: [NOTICE.md](NOTICE.md). Proyecto personal, no afiliado a AdGuard.
