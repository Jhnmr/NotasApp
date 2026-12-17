# Clippings

Aplicación de escritorio para guardar y reutilizar **plantillas de texto** (respuestas de correo, mensajes de chat,
notas de soporte). Cada plantilla puede llevar variables como `$nombre` o `$ticket`: la app crea un campo por cada
una, las reemplaza y deja el texto listo para copiar.

![Pantalla de inicio](docs/img/inicio.png)

| Usar una plantilla | Crear una plantilla (tema claro) |
| --- | --- |
| ![Plantillas](docs/img/clippings.png) | ![Nueva plantilla](docs/img/nuevo.png) |

## Qué hace

- Organiza las plantillas por **área** y **tipo** (por ejemplo, Soporte → Correos).
- Detecta las variables `$...` del texto y genera un campo para cada una.
- Copia el resultado al portapapeles con un clic.
- Desactiva plantillas que ya no se usan y las reactiva cuando hacen falta.
- Tema claro y oscuro, menú lateral plegable y avisos tipo *toast*.

## Tecnologías

Java 21 · Swing · [FlatLaf](https://www.formdev.com/flatlaf/) · Gradle · GitHub Actions

Las plantillas se guardan como archivos `.txt` en `~/Clippings/Activos` y `~/Clippings/Inactivos`, así que se
pueden respaldar o sincronizar con cualquier servicio de archivos.

## Ejecutar

Necesitas Java 21.

```bash
gradle run          # abre la app
gradle jar          # crea build/libs/Clippings.jar con todo incluido
java -jar build/libs/Clippings.jar
```

Para usar otra carpeta: `java -Dclippings.home=/ruta/a/mis/plantillas -jar build/libs/Clippings.jar`
(o la variable de entorno `CLIPPINGS_HOME`).

Cada cambio en `main` compila el `.jar` en GitHub Actions; se descarga desde la pestaña **Actions**.

El proyecto también abre en NetBeans (`nbproject/`).

## Estructura

```
src/Vista, src/Vistas   ventanas y formularios
src/BL, src/DAL, src/ET capas de lógica, acceso a archivos y entidades
src/menu                menú lateral animado
src/util/AppPaths.java  carpetas donde se guardan las plantillas
src/theme               colores de FlatLaf (claro y oscuro)
```

## Créditos

Proyecto de práctica profesional de estudiantes del COVAO (noviembre de 2023), por José Emanuel Torres y
Jhonmar Arguello.

## Licencia

Código privado. Todos los derechos reservados: se puede ver como muestra de trabajo, pero no copiar ni usar sin permiso. Ver [LICENSE](LICENSE).
