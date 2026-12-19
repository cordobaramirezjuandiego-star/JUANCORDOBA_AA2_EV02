package com.sena.productos.servlet;

import com.sena.productos.dao.ProductoDAO;
import com.sena.productos.modelo.Producto;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Controlador del módulo de productos.
 *
 * Métodos GET (consultas, no cambian datos):
 *   /productos                    -> listado
 *   /productos?q=texto            -> búsqueda
 *   /productos?accion=nuevo       -> formulario vacío
 *   /productos?accion=editar&codigo=101 -> formulario con los datos
 *
 * Métodos POST (envían formularios y cambian datos):
 *   accion=guardar  -> registra o actualiza un producto
 *   accion=eliminar -> elimina un producto
 */
@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String VISTA_LISTADO = "/WEB-INF/vistas/listado.jsp";
    private static final String VISTA_FORMULARIO = "/WEB-INF/vistas/formulario.jsp";

    private final ProductoDAO dao = ProductoDAO.getInstancia();

    // ---------------------------------------------------------------- GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        if (!hayUsuarioEnSesion(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "editar":
                mostrarFormularioEditar(request, response);
                break;
            default:
                mostrarListado(request, response);
                break;
        }
    }

    private void mostrarListado(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String q = request.getParameter("q");
        List<Producto> lista;
        if (q != null && !q.trim().isEmpty()) {
            lista = dao.buscar(q);
            request.setAttribute("q", q.trim());
        } else {
            lista = dao.listar();
        }
        request.setAttribute("productos", lista);
        request.getRequestDispatcher(VISTA_LISTADO).forward(request, response);
    }

    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("modo", "crear");
        request.getRequestDispatcher(VISTA_FORMULARIO).forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Producto producto = null;
        try {
            producto = dao.obtener(Integer.parseInt(request.getParameter("codigo")));
        } catch (NumberFormatException e) {
            // Si el código no es un número, se trata igual que si no existiera
        }

        if (producto == null) {
            irAlListadoConMensaje(request, response, "error", "El producto que intenta editar no existe.");
            return;
        }

        request.setAttribute("modo", "editar");
        request.setAttribute("v_codigo", String.valueOf(producto.getCodigo()));
        request.setAttribute("v_nombre", producto.getNombre());
        request.setAttribute("v_precio", String.valueOf(producto.getPrecio()));
        request.setAttribute("v_cantidad", String.valueOf(producto.getCantidad()));
        request.getRequestDispatcher(VISTA_FORMULARIO).forward(request, response);
    }

    // --------------------------------------------------------------- POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!hayUsuarioEnSesion(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("guardar".equals(accion)) {
            guardarProducto(request, response);
        } else if ("eliminar".equals(accion)) {
            eliminarProducto(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/productos");
        }
    }

    private void guardarProducto(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String modo = "editar".equals(request.getParameter("modo")) ? "editar" : "crear";
        String codigoTxt = valor(request, "codigo");
        String nombre = valor(request, "nombre");
        String precioTxt = valor(request, "precio");
        String cantidadTxt = valor(request, "cantidad");

        // Validaciones del lado del servidor
        String error = null;
        int codigo = 0;
        double precio = 0;
        int cantidad = 0;
        try {
            codigo = Integer.parseInt(codigoTxt);
            precio = Double.parseDouble(precioTxt);
            cantidad = Integer.parseInt(cantidadTxt);
        } catch (NumberFormatException e) {
            error = "Código, precio y cantidad deben ser números válidos.";
        }

        if (error == null) {
            if (codigo <= 0) {
                error = "El código debe ser un número mayor que cero.";
            } else if (nombre.isEmpty()) {
                error = "El nombre del producto es obligatorio.";
            } else if (precio < 0) {
                error = "El precio no puede ser negativo.";
            } else if (cantidad < 0) {
                error = "La cantidad no puede ser negativa.";
            } else if (modo.equals("crear") && dao.existe(codigo)) {
                error = "Ya existe un producto con el código " + codigo + ".";
            }
        }

        // Si hay error se vuelve al formulario conservando lo que escribió el usuario
        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("modo", modo);
            request.setAttribute("v_codigo", codigoTxt);
            request.setAttribute("v_nombre", nombre);
            request.setAttribute("v_precio", precioTxt);
            request.setAttribute("v_cantidad", cantidadTxt);
            request.getRequestDispatcher(VISTA_FORMULARIO).forward(request, response);
            return;
        }

        Producto producto = new Producto(codigo, nombre, precio, cantidad);
        if (modo.equals("crear")) {
            dao.agregar(producto);
            irAlListadoComMensaje(request, response, "mensaje", "Producto registrado correctamente.");
        } else if (dao.actualizar(producto)) {
            irAlListadoComMensaje(request, response, "mensaje", "Producto actualizado correctamente.");
        } else {
            irAlListadoConMensaje(request, response, "error", "No se encontró el producto a actualizar.");
        }
    }

    private void eliminarProducto(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        try {
            int codigo = Integer.parseInt(request.getParameter("codigo"));
            if (dao.eliminar(codigo)) {
                irAlListadoConMensaje(request, response, "mensaje", "Producto eliminado correctamente.");
                return;
            }
        } catch (NumberFormatException e) {
            // se informa abajo
        }
        irAlListadoConMensaje(request, response, "error", "No se pudo eliminar el producto.");
    }

    // ------------------------------------------------------------ Apoyo
    private boolean hayUsuarioEnSesion(HttpServletRequest request) {
        HttpSession sesion = request.getSession(false);
        return sesion != null && sesion.getAttribute("usuario") != null;
    }

    private String valor(HttpServletRequest request, String nombre) {
        String v = request.getParameter(nombre);
        return v == null ? "" : v.trim();
    }

    // Guarda el aviso en la sesión y redirige, para que al recargar la página
    // no se vuelva a enviar el formulario (patrón Post-Redirect-Get).
    private void irAlListadoConMensaje(HttpServletRequest request, HttpServletResponse response,
            String tipo, String texto) throws IOException {

        request.getSession().setAttribute(tipo, texto);
        response.sendRedirect(request.getContextPath() + "/productos");
    }
}
