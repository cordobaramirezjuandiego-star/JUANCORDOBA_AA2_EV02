<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, java.util.Locale, java.text.NumberFormat" %>
<%@ page import="com.sena.productos.modelo.Producto, com.sena.productos.util.Texto" %>

<%-- Declaración JSP: método que se puede usar en toda la página --%>
<%!
    private String dinero(double valor) {
        return NumberFormat.getCurrencyInstance(new Locale("es", "CO")).format(valor);
    }
%>

<jsp:include page="encabezado.jsp">
    <jsp:param name="titulo" value="Listado de productos" />
</jsp:include>

<%
    // Scriptlet: se leen los datos que dejó el servlet
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    String q = (String) request.getAttribute("q");

    // Avisos que se guardaron en la sesión después de guardar/eliminar
    String mensaje = (String) session.getAttribute("mensaje");
    String error = (String) session.getAttribute("error");
    session.removeAttribute("mensaje");
    session.removeAttribute("error");

    double totalInventario = 0;
%>

<main class="contenedor">
    <div class="tarjeta">
        <h2>Listado de productos</h2>

        <% if (mensaje != null) { %>
            <div class="aviso ok"><%= Texto.escapar(mensaje) %></div>
        <% } %>
        <% if (error != null) { %>
            <div class="aviso error"><%= Texto.escapar(error) %></div>
        <% } %>

        <!-- Formulario de búsqueda: usa el método GET -->
        <form class="buscador" action="<%= request.getContextPath() %>/productos" method="get">
            <input type="text" name="q" placeholder="Buscar por código o nombre"
                   value="<%= q == null ? "" : Texto.escapar(q) %>">
            <button type="submit" class="boton">Buscar</button>
            <a class="boton gris" href="<%= request.getContextPath() %>/productos">Ver todo</a>
            <a class="boton"
               href="<%= request.getContextPath() %>/productos?accion=nuevo">+ Nuevo producto</a>
        </form>

        <% if (productos == null || productos.isEmpty()) { %>
            <p>No hay productos para mostrar.</p>
        <% } else { %>
            <table>
                <thead>
                    <tr>
                        <th>Código</th>
                        <th>Nombre</th>
                        <th class="num">Precio</th>
                        <th class="num">Cantidad</th>
                        <th class="num">Total</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <% for (Producto p : productos) {
                       totalInventario += p.calcularTotal();
                %>
                    <tr>
                        <td><%= p.getCodigo() %></td>
                        <td><%= Texto.escapar(p.getNombre()) %></td>
                        <td class="num"><%= dinero(p.getPrecio()) %></td>
                        <td class="num"><%= p.getCantidad() %></td>
                        <td class="num"><%= dinero(p.calcularTotal()) %></td>
                        <td class="celda-acciones">
                            <!-- Editar: GET (solo consulta el producto) -->
                            <a class="boton chico gris"
                               href="<%= request.getContextPath() %>/productos?accion=editar&codigo=<%= p.getCodigo() %>">Editar</a>

                            <!-- Eliminar: POST (cambia datos) -->
                            <form action="<%= request.getContextPath() %>/productos" method="post"
                                  onsubmit="return confirm('¿Seguro que desea eliminar este producto?');">
                                <input type="hidden" name="accion" value="eliminar">
                                <input type="hidden" name="codigo" value="<%= p.getCodigo() %>">
                                <button type="submit" class="boton chico rojo">Eliminar</button>
                            </form>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
            <p class="resumen">
                Productos: <%= productos.size() %> &nbsp;|&nbsp;
                Valor total del inventario: <%= dinero(totalInventario) %>
            </p>
        <% } %>
    </div>
</main>

<%@ include file="pie.jsp" %>
