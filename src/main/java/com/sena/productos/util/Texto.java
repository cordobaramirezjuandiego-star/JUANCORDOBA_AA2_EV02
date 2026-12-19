package com.sena.productos.util;

/**
 * Utilidades pequeñas para manejar texto en las páginas JSP.
 */
public class Texto {

    private Texto() {
    }

    // Cambia los caracteres especiales de HTML para que lo que escribe
    // el usuario no se interprete como código en la página.
    public static String escapar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
