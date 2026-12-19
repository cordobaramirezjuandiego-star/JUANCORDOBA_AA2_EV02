# Gestión de Productos Web — AA3_EV01

Módulo web de inventario para registrar, consultar, actualizar y eliminar productos.
Se construye con la arquitectura trabajada en el componente formativo: **Node.js + Express + MongoDB/Mongoose** en el back-end y **Angular + Materialize** en el front-end.

## Requisitos
- Node.js 18 o superior y npm.
- MongoDB local o MongoDB Atlas.
- Angular CLI compatible con Angular 17 (`npm install -g @angular/cli`).

## Estructura
- `backend/`: API REST, modelos, controladores y rutas.
- `frontend/`: aplicación Angular, modelo, servicio y componente.
- `docs/`: artefactos de análisis y diseño usados para orientar la codificación.
- `.gitignore`: excluye dependencias, secretos y compilados.

## Instalación y ejecución

### 1. Base de datos
Inicie MongoDB localmente o cree una base en MongoDB Atlas. La aplicación crea la colección `productos` al guardar el primer registro.

### 2. Back-end
```bash
cd backend
cp .env.example .env
npm install
npm run dev
```
Configure `MONGODB_URI` en `backend/.env`. Por defecto se usa `mongodb://127.0.0.1:27017/gestion_productos`.
La API queda disponible en `http://localhost:3000/api/productos`.

### 3. Front-end
En otra terminal:
```bash
cd frontend
npm install
npm start
```
Abra `http://localhost:4200`.

## Operaciones de la API
| Método | Ruta | Acción |
|---|---|---|
| GET | `/api/productos` | Listar productos |
| GET | `/api/productos/:id` | Consultar un producto |
| POST | `/api/productos` | Crear producto |
| PUT | `/api/productos/:id` | Actualizar producto |
| DELETE | `/api/productos/:id` | Eliminar producto |
| GET | `/api/health` | Estado del servicio |

Ejemplo de JSON:
```json
{
  "codigo": "PRD-001",
  "nombre": "Teclado inalámbrico",
  "descripcion": "Teclado USB",
  "precio": 85000,
  "cantidad": 12,
  "categoria": "Accesorios"
}
```

## Pruebas manuales
1. Consultar `GET /api/health`.
2. Crear un producto mediante el formulario o `POST /api/productos`.
3. Verificarlo con `GET /api/productos`.
4. Editar el registro y confirmar con `GET /api/productos/:id`.
5. Eliminarlo y comprobar que ya no aparece.

## Versionamiento
El proyecto está preparado para Git:
```bash
git init
git add .
git commit -m "Construir módulo web de gestión de productos AA3_EV01"
git branch -M main
git remote add origin https://github.com/cordobaramirezjuandiego-star/JUANCORDOBA_AA2_EV02.git
git push -u origin main
```
Para no sobrescribir la evidencia anterior, se recomienda publicar este módulo en una carpeta `AA3_EV01/` o en una rama independiente del repositorio existente. El enlace de referencia se encuentra en `enlace_repositorio.txt`.

## Consideraciones
- No se incluyen `node_modules` ni credenciales.
- El proyecto debe instalar dependencias y conectarse a MongoDB en el equipo donde se ejecute.
- No se afirma que fue desplegado o probado en un servidor externo; las instrucciones anteriores permiten realizar la verificación local.
