# Plan de pruebas manuales

| Caso | Acción | Resultado esperado |
|---|---|---|
| CP-01 | Abrir `GET /api/health` | Respuesta JSON con estado activo. |
| CP-02 | Crear producto con todos los campos válidos | HTTP 201 y producto almacenado. |
| CP-03 | Crear producto con código repetido | HTTP 409 con mensaje de duplicidad. |
| CP-04 | Consultar listado | HTTP 200 y arreglo de productos. |
| CP-05 | Consultar ID inexistente | HTTP 404. |
| CP-06 | Actualizar precio/cantidad | HTTP 200 y valores actualizados. |
| CP-07 | Enviar precio o cantidad negativa | HTTP 400 por validación. |
| CP-08 | Eliminar producto existente | HTTP 200 y registro retirado. |

Las pruebas son una guía de ejecución. Deben realizarse en el equipo con Node.js y MongoDB configurados; este paquete no incluye evidencia de ejecución real.
