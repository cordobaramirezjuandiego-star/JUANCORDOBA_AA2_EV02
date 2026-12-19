<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.sena.productos.util.Texto" %>

<%-- Acción JSP: incluye el encabezado y le pasa el título de la página --%>
<jsp:include page="encabezado.jsp">
    <jsp:param name="titulo" value="Iniciar sesión" />
</jsp:include>

<%
    String error = (String) request.getAttribute("error");
    String usuarioEscrito = (String) request.getAttribute("usuarioEscrito");
    if (usuarioEscrito == null) {
        usuarioEscrito = "";
    }
%>

<main class="contenedor login">
    <div class="tarjeta">
        <h2>Iniciar sesión</h2>

        <% if (error != null) { %>
            <div class="aviso error"><%= Texto.escapar(error) %></div>
        <% } %>

        <!-- Formulario HTML que envía los datos por POST al servlet /login -->
        <form action="<%= request.getContextPath() %>/login" method="post">
            <label for="usuario">Usuario</label>
            <input type="text" id="usuario" name="usuario"
                   value="<%= Texto.escapar(usuarioEscrito) %>" required autofocus>

            <label for="clave">Clave</label>
            <input type="password" id="clave" name="clave" required>

            <div class="acciones">
                <button type="submit" class="boton">Ingresar</button>
            </div>
        </form>
        <p style="color:#6b7785;font-size:.85rem;margin-bottom:0;">
            Usuario de prueba: <strong>admin</strong> / clave: <strong>1234</strong>
        </p>
    </div>
</main>

<%@ include file="pie.jsp" %>
