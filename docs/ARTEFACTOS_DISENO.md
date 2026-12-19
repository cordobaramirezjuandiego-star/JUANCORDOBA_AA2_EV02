# Artefactos del ciclo de vida del software — AA3_EV01

## 1. Proyecto seleccionado
Se continúa con el proyecto web **Gestión de Productos**, definido en las evidencias anteriores. El módulo permite administrar el inventario mediante operaciones CRUD.

## 2. Alcance funcional
- Registrar productos con código, nombre, descripción, precio, cantidad y categoría.
- Consultar el listado y los datos de un producto.
- Modificar la información de un producto.
- Eliminar productos.
- Validar campos obligatorios, valores numéricos y código único.

## 3. Historias de usuario
| ID | Historia | Criterio de aceptación |
|---|---|---|
| HU-01 | Como administrador quiero registrar un producto para mantener actualizado el inventario. | Se guarda si los campos requeridos son válidos y el código no existe. |
| HU-02 | Como administrador quiero consultar los productos para conocer el inventario. | Se muestra el listado y los datos de cada producto. |
| HU-03 | Como administrador quiero editar un producto para corregir o actualizar sus datos. | Los cambios persisten y se reflejan en el listado. |
| HU-04 | Como administrador quiero eliminar un producto para retirar referencias que ya no se manejan. | El registro deja de aparecer después de confirmar la eliminación. |

## 4. Casos de uso
- **CU-01 Registrar producto:** el administrador diligencia el formulario y solicita guardar; el sistema valida y persiste.
- **CU-02 Consultar productos:** el administrador abre el módulo; el sistema consulta la API y presenta el inventario.
- **CU-03 Actualizar producto:** el administrador selecciona editar, cambia los campos y guarda.
- **CU-04 Eliminar producto:** el administrador solicita eliminar y confirma la acción.

## 5. Diagrama de casos de uso
```mermaid
flowchart LR
    A[Administrador] --> B((Registrar producto))
    A --> C((Consultar productos))
    A --> D((Actualizar producto))
    A --> E((Eliminar producto))
    B --> F[Validar datos]
    D --> F
```

## 6. Diagrama de clases / dominio
```mermaid
classDiagram
    class Producto {
      +ObjectId _id
      +String codigo
      +String nombre
      +String descripcion
      +Number precio
      +Number cantidad
      +String categoria
      +Date createdAt
      +Date updatedAt
    }
    class ProductoController {
      +listar(req,res)
      +obtenerPorId(req,res)
      +crear(req,res)
      +actualizar(req,res)
      +eliminar(req,res)
    }
    class ProductoService {
      +listar()
      +obtenerPorId(id)
      +crear(producto)
      +actualizar(id,producto)
      +eliminar(id)
    }
    class ProductoComponent {
      +productos
      +productoForm
      +cargarProductos()
      +guardarProducto()
      +editarProducto()
      +eliminarProducto()
    }
    ProductoController --> Producto
    ProductoComponent --> ProductoService
```

## 7. Prototipo textual de interfaz
- Encabezado: “Gestión de Productos”.
- Formulario: código, nombre, descripción, precio, cantidad y categoría.
- Acciones: Guardar / Actualizar y Limpiar.
- Tabla: código, nombre, categoría, precio, cantidad y acciones Editar / Eliminar.
- Mensajes de resultado y validación visibles para el usuario.

## 8. Arquitectura y plan de trabajo
1. Modelado de datos con Mongoose.
2. Construcción de API REST con Express y controladores.
3. Configuración de conexión MongoDB mediante variables de entorno.
4. Construcción de interfaz Angular con modelo, servicio y componente.
5. Aplicación de estilos Materialize.
6. Verificación manual de operaciones CRUD.
7. Versionamiento de cambios con Git y publicación en GitHub.

## 9. Estándares de codificación
- Clases y componentes en PascalCase (`Producto`, `ProductosComponent`).
- Variables y métodos en camelCase (`productoActual`, `listarProductos`).
- Constantes en mayúsculas cuando representan configuración (`API_URL`).
- Archivos y rutas en minúsculas con guiones cuando corresponda.
- Separación de responsabilidades: modelos, controladores, rutas y servicios.
- Comentarios breves para explicar decisiones y secciones relevantes.
- Validación de datos y manejo centralizado de errores en el servidor.
