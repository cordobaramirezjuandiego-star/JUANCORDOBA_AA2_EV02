package com.sena.productos.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Inicio de sesión.
 * GET  -> muestra el formulario de login.
 * POST -> recibe usuario y clave, los valida y crea la sesión.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Credenciales de prueba para el módulo
    private static final String USUARIO_VALIDO = "admin";
    private static final String CLAVE_VALIDA = "1234";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Si ya inició sesión, lo llevamos directo al listado
        HttpSession sesion = request.getSession(false);
        if (sesion != null && sesion.getAttribute("usuario") != null) {
            response.sendRedirect(request.getContextPath() + "/productos");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        if (usuario == null || usuario.trim().isEmpty() || clave == null || clave.isEmpty()) {
            request.setAttribute("error", "Debe escribir el usuario y la clave.");
            request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
            return;
        }

        if (USUARIO_VALIDO.equals(usuario.trim()) && CLAVE_VALIDA.equals(clave)) {
            HttpSession sesion = request.getSession(true);
            request.changeSessionId();              // evita reutilizar una sesión anterior
            session.setAttribute("usuario", usuario.trim());
            session.setMaxInactiveInterval(15 * 60); // 15 minutos sin actividad
            response.sendRedirect(request.getContextPath() + "/productos");
        } else {
            request.setAttribute("error", "Usuario o clave incorrectos.");
            request.setAttribute("usuarioEscrito", usuario.trim());
            request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
        }
    }
}
