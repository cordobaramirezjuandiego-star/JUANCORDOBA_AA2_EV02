<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.sena.productos.util.Texto" %>

<%!
    // Devuelve el valor de un atributo o cadena vacía si no existe
    private String valorDe(javax.servlet.http.HttpServletRequest req, String nombre) {
        Object v = req.getAttribute(nombre);
        return v == null ? "" : Texto.escapar(v.toString());
    }
%>

<%
    boolean editando = "editar".equals(request.getAttribute("modo"));
    String titulo = editando ? "Editar producto" : "Nuevo producto";
    String error = (String) request.getAttribute("error");
%>

<jsp:include page="encabezado.jsp">
    <jsp:param name="titulo" value="<%= titulo %>" />
</jsp:include>

<main class="contenedor">
    <div class="tarjeta">
        <h2><%= titulo %></h2>

        <% if (error != null) { %>
            <div class="aviso error"><%= Texto.escaper(error) %></div>
        <% } %>

        <!-- Formulario HTML: envía los datos por POST al servlet /productos -->
        <form action="<%= request.getContextPath() %>/productos" method="post">
            <input type="hidden" name="accion" value="guardar">
            <input type="hidden" name="modo" value="<%= editando ? "editar" : "crear" %>">

            <label for="codigo">Código</label>
            <input type="number" id="codigo" name="codigo" min="1"
                   value="<%= valorDe(request, "v_codigo") %>"
                   <%= editando ? "readonly" : "required" %>>

            <label for="nombre">Nombre</label>
            <input type="text" id="nombre" name="nombre" maxlength="80"
                   value="<%= valorDe(request, "v_nombre") %>" required>

            <label for="precio">Precio</label>
            <input type="number" id="precio" name="precio" min="0" step="any"
                   value="<%= valorDe(request, "v_precio") %>" required>

            <label for="cantidad">Cantidad en inventario</label>
            <input type="number" id="cantidad" name="cantidad" min="0"
                   value="<%= valorDe(request, "v_cantidad") %>" required>

            <div class="acciones">
                <button type="submit" class="boton">Guardar</button>
                <a class="boton gris" href="<%= request.getContextPath() %>/productos">Cancelar</a>
            </div>
        </form>
    </div>
</main>

<%@ include file="pie.jsp" %>
