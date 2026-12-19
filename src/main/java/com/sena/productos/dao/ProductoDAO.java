package com.sena.productos.dao;

import com.sena.productos.modelo.Producto;
import java.util.ArrayList;
import java.util.List;

/**
 * Se encarga de guardar y consultar los productos.
 * Para esta entrega los datos se guardan en memoria (una lista),
 * así el proyecto funciona sin configurar base de datos.
 * Si más adelante se conecta con JDBC, solo hay que cambiar esta clase.
 */
public class ProductoDAO {

    private static final ProductoDAO INSTANCIA = new ProductoDAO();

    private final List<Producto> productos = new ArrayList<Producto>();

    private ProductoDAO() {
        // Datos de ejemplo para que el listado no salga vacío
        productos.add(new Producto(101, "Teclado USB", 45000, 20));
        productos.add(new Producto(102, "Mouse inalámbrico", 38000, 35));
        productos.add(new Producto(103, "Monitor 24 pulgadas", 620000, 8));
    }

    public static ProductoDAO getInstancia() {
        return INSTANCIA;
    }

    public synchronized List<Producto> listar() {
        return new ArrayList<Producto>(productos);
    }

    // Busca por código o por parte del nombre
    public synchronized List<Producto> buscar(String texto) {
        List<Producto> resultado = new ArrayList<Producto>();
        String filtro = texto.trim().toLowerCase();
        for (Producto p : productos) {
            boolean coincideNombre = p.getNombre().toLowerCase().contains(filtro);
            boolean coincideCodigo = String.valueOf(p.getCodigo()).equals(filtro);
            if (coincideNombre || coincideCodigo) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public synchronized Producto obtener(int codigo) {
        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public synchronized boolean existe(int codigo) {
        return obtener(codigo) != null;
    }

    public synchronized void agregar(Producto producto) {
        productos.add(producto);
    }

    public synchronized boolean actualizar(Producto nuevo) {
        Producto actual = obtener(nuevo.getCodigo());
        if (actual == null) {
            return false;
        }
        actual.setNombre(nuevo.getNombre());
        actual.setPrecio(nuevo.getPrecio());
        actual.setCantidad(nuevo.getCantidad());
        return true;
    }

    public synchronized boolean eliminar(int codigo) {
        Producto p = obtener(codigo);
        return p != null && productos.remove(p);
    }
}
