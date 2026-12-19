<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.sena.productos.util.Texto" %>
<%
    // El título llega desde la página que incluye este fragmento (jsp:param)
    String titulo = request.getParameter("titulo");
    if (titulo == null) {
        titulo = "Gestión de Productos";
    }
    String usuarioSesion = (String) session.getAttribute("usuario");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><%= Texto.escapar(titulo) %> | Inventario</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilo.css">
</head>
<body>
<% if (usuarioSesion != null) { %>
    <header class="barra">
        <h1>Inventario de productos</h1>
        <nav>
            <span>Usuario: <strong><%= Texto.escapar(usuarioSesion) %></strong></span>
            <a href="<%= request.getContextPath() %>/productos">Productos</a>
            <a href="<%= request.getContextPath() %>/logout">Cerrar sesión</a>
        </nav>
    </header>
<% } %>
