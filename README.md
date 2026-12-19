# Gestión de Productos Web

Módulo de inventario hecho con **Servlets y JSP** para el Tecnólogo en Análisis y Desarrollo de Software (SENA).
Permite iniciar sesión y administrar productos: listar, buscar, registrar, editar y eliminar.

## Qué se pidió y dónde está

| Requisito | Dónde se cumple |
|---|---|
| Formularios HTML con servlets | `login.jsp` y `formulario.jsp` envían datos a `LoginServlet` y `ProductoServlet`; `listado.jsp` trae el buscador y el botón eliminar |
| Métodos **GET** | Listado, búsqueda (`?q=`), abrir formulario nuevo/editar (`?accion=`), cerrar sesión |
| Métodos **POST** | Iniciar sesión, guardar (crear/actualizar) y eliminar producto |
| Elementos de JSP | Directivas `@page` e `@include`, declaraciones `<%! %>`, scriptlets `<% %>`, expresiones `<%= %>` y acciones `jsp:include` con `jsp:param` |
| Sesiones | `HttpSession` guarda el usuario; sin sesión no se puede entrar a `/productos` |
| Versionamiento | Proyecto con Git (ver historial con `git log --oneline`) |

## Estructura

```
src/main/java/com/sena/productos/
    modelo/Producto.java          clase Producto (código, nombre, precio, cantidad)
    dao/ProductoDAO.java          guarda y consulta los productos (en memoria)
    servlet/LoginServlet.java     /login   (GET y POST)
    servlet/LogoutServlet.java    /logout  (GET)
    servlet/ProductoServlet.java  /productos (GET y POST)
    util/Texto.java               escapa texto para mostrarlo seguro en HTML
src/main/webapp/
    index.html                    redirige al login
    css/estilo.css
    WEB-INF/web.xml
    WEB-INF/vistas/               login.jsp, listado.jsp, formulario.jsp, encabezado.jsp, pie.jsp
```

## Cómo ejecutarlo

**Requisitos:** JDK 8 o superior y Apache Tomcat 9 (usa `javax.servlet`, igual que en el componente formativo).

**Opción A - NetBeans o Eclipse**
1. Abrir el proyecto como proyecto Maven (File > Open Project / Import > Existing Maven Projects).
2. Clic derecho sobre el proyecto > Run (o Run on Server) y elegir Tomcat 9.
3. Abrir `http://localhost:8080/gestion-productos/`

**Opción B - Maven**
```
mvn clean package          # genera target/gestion-productos.war
```
Copiar el `.war` a la carpeta `webapps` de Tomcat 9 y abrir `http://localhost:8080/gestion-productos/`.
(También sirve `mvn jetty:run`, que no necesita Tomcat.)

**Usuario de prueba:** `admin` / clave `1234`

> Los productos se guardan en memoria: al reiniciar el servidor vuelven los tres de ejemplo.
> Si más adelante se conecta una base de datos con JDBC, solo hay que cambiar `ProductoDAO`.
> Con Tomcat 10 o superior no funciona, porque cambia `javax` por `jakarta`.

## Validaciones

- Usuario y clave obligatorios.
- Código numérico mayor que cero y que no esté repetido.
- Nombre obligatorio; precio y cantidad numéricos y no negativos.
- Si hay un error, el formulario vuelve a mostrarse con lo que el usuario ya había escrito.
