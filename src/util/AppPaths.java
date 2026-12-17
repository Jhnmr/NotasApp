package util;

import java.io.File;

/**
 * Carpetas donde la aplicación guarda los clippings.
 *
 * Por defecto usa {@code ~/Clippings}. Se puede cambiar al arrancar con
 * {@code -Dclippings.home=/otra/carpeta} o con la variable de entorno {@code CLIPPINGS_HOME}.
 */
public final class AppPaths {

    public static final String BASE = resolverBase();
    public static final String ACTIVOS = BASE + File.separator + "Activos";
    public static final String INACTIVOS = BASE + File.separator + "Inactivos";

    private AppPaths() {
    }

    private static String resolverBase() {
        String propiedad = System.getProperty("clippings.home");
        if (propiedad != null && !propiedad.isBlank()) {
            return propiedad;
        }
        String entorno = System.getenv("CLIPPINGS_HOME");
        if (entorno != null && !entorno.isBlank()) {
            return entorno;
        }
        return System.getProperty("user.home") + File.separator + "Clippings";
    }

    /** Crea las carpetas base si todavía no existen. */
    public static void asegurarCarpetas() {
        new File(ACTIVOS).mkdirs();
        new File(INACTIVOS).mkdirs();
    }
}
